package com.mediacenter.tv.data.addon

import android.content.Context
import androidx.annotation.Keep
import com.google.gson.Gson
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.mediacenter.tv.data.addon.model.*
import com.mediacenter.tv.data.db.dao.AddonDao
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.mozilla.javascript.Context as RhinoContext
import org.mozilla.javascript.Scriptable
import org.mozilla.javascript.ScriptableObject
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.GZIPInputStream
import java.util.zip.ZipInputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AddonManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val addonDao: AddonDao,
    private val httpClient: OkHttpClient,
    private val gson: Gson
) {

    private val addonsDir: File get() = File(context.filesDir, "addons")
    private val addonResponseCache = ConcurrentHashMap<String, AddonResult>()
    private val addonHttpCache = ConcurrentHashMap<String, CachedHttpResponse>()
    private val scriptCache = ConcurrentHashMap<String, String>()

    // Schnellerer HTTP-Client fuer Addon-Aufrufe (Hoster-Resolution etc.)
    private val addonHttpClient: OkHttpClient = httpClient.newBuilder()
        .connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(12, java.util.concurrent.TimeUnit.SECONDS)
        .writeTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
        .followRedirects(true)
        .followSslRedirects(true)
        .build()

    val installedAddons: Flow<List<Addon>> = addonDao.observeAll()

    // ──────────────────────────────────────────────
    // Repository durchsuchen
    // ──────────────────────────────────────────────

    suspend fun fetchRepoManifest(repoUrl: String): Result<AddonRepoManifest> =
        withContext(Dispatchers.IO) {
            runCatching {
                val body = readTextFromSource(repoUrl)

                // Kodi addons.xml (XML) oder eigenes JSON-Format erkennen
                if (KodiRepoParser.isXml(body)) {
                    val baseUrl = repoUrl.substringBeforeLast("/")
                    KodiRepoParser.parse(body, baseUrl)
                } else {
                    parseJsonRepoManifest(body)
                }
            }.map { repo ->
                repo.copy(addons = repo.addons.map(CompatAddonAdapters::apply))
            }
        }

    // ──────────────────────────────────────────────
    // Addon installieren (ZIP herunterladen + entpacken)
    // ──────────────────────────────────────────────

    suspend fun installAddon(manifest: AddonManifest): Result<Addon> =
        withContext(Dispatchers.IO) {
            runCatching {
                if (!manifest.isDirectlySupported) {
                    error(manifest.supportMessage)
                }

                val addonDir = File(addonsDir, manifest.id).also { it.mkdirs() }

                if (manifest.downloadUrl.startsWith(ASSET_SCHEME)) {
                    copyAssetDirectory(
                        assetPath = manifest.downloadUrl.removePrefix(ASSET_SCHEME),
                        outputDir = addonDir
                    )
                } else {
                    val response = httpClient.newCall(
                        Request.Builder().url(manifest.downloadUrl).build()
                    ).execute()
                    val body = response.body ?: error("Empty response")

                    ZipInputStream(body.byteStream()).use { zip ->
                        var entry = zip.nextEntry
                        while (entry != null) {
                            if (!entry.isDirectory) {
                                val outFile = File(addonDir, entry.name)
                                outFile.parentFile?.mkdirs()
                                FileOutputStream(outFile).use { out -> zip.copyTo(out) }
                            }
                            zip.closeEntry()
                            entry = zip.nextEntry
                        }
                    }
                }

                val scriptFile = resolveEntryScript(addonDir, manifest.entryScript)
                if (!scriptFile.exists()) {
                    addonDir.deleteRecursively()
                    error("Addon-Skript nicht gefunden: ${manifest.entryScript}")
                }
                if (scriptFile.extension.lowercase() != "js") {
                    addonDir.deleteRecursively()
                    error("Dieses Addon nutzt ${scriptFile.extension.ifEmpty { "eine unbekannte Runtime" }}. Aktuell sind nur direkte MediaCenter-JavaScript-Addons aktiv. Ein leichter Kodi-Adapter ist erst fuer ausgewaehlte Quellen geplant.")
                }

                val addon = Addon(
                    id = manifest.id,
                    name = manifest.name,
                    version = manifest.version,
                    description = manifest.description,
                    author = manifest.author,
                    iconUrl = manifest.iconUrl,
                    type = when (manifest.type) {
                        "audio" -> AddonType.AUDIO
                        "image" -> AddonType.IMAGE
                        "universal" -> AddonType.UNIVERSAL
                        else -> AddonType.VIDEO
                    },
                    sourceUrl = manifest.downloadUrl,
                    scriptPath = scriptFile.absolutePath,
                    manifestJson = gson.toJson(manifest),
                    isAdult = manifest.isAdult
                )
                addonDao.upsert(addon)
                clearAddonCache(addon.id)

                validateAddonScript(scriptFile).getOrElse { error ->
                    addonDao.deleteById(addon.id)
                    addonDir.deleteRecursively()
                    throw IllegalStateException(
                        "Addon konnte nicht validiert werden: ${error.message ?: "unbekannter Fehler"}",
                        error
                    )
                }
                addon
            }
        }

    // ──────────────────────────────────────────────
    // Addon deinstallieren
    // ──────────────────────────────────────────────

    suspend fun uninstallAddon(addonId: String) = withContext(Dispatchers.IO) {
        addonDao.deleteById(addonId)
        clearAddonCache(addonId)
        File(addonsDir, addonId).deleteRecursively()
    }

    suspend fun toggleAddon(addonId: String, enabled: Boolean) = withContext(Dispatchers.IO) {
        val addon = addonDao.findById(addonId) ?: return@withContext
        clearAddonCache(addonId)
        addonDao.upsert(addon.copy(status = if (enabled) AddonStatus.INSTALLED else AddonStatus.DISABLED))
    }

    // ──────────────────────────────────────────────
    // Addon ausführen (Rhino JS)
    // ──────────────────────────────────────────────

    /**
     * Führt die addon-seitige JS-Funktion aus und gibt das Ergebnis zurück.
     * Das Addon-Script muss eine globale Funktion exportieren:
     *   function getCategories() { return JSON.stringify({categories: [...]}); }
     *   function getItems(categoryUrl) { return JSON.stringify({items: [...]}); }
     */
    suspend fun executeAddon(
        addonId: String,
        functionName: String,
        args: Map<String, String> = emptyMap()
    ): Result<AddonResult> = withContext(Dispatchers.IO) {
        runCatching {
            val cacheKey = buildCacheKey(addonId, functionName, args)
            if (functionName != "getStreamLinks") {
                addonResponseCache[cacheKey]?.let { return@runCatching it }
            }

            val addon = addonDao.findById(addonId) ?: error("Addon $addonId not found")
            if (addon.status != AddonStatus.INSTALLED) error("Addon disabled")

            val scriptFile = File(addon.scriptPath)
            if (!scriptFile.exists()) error("Script not found: ${addon.scriptPath}")

            val script = scriptCache.getOrPut(addon.scriptPath) { scriptFile.readText() }

            // HTTP-Helper, den Addons nutzen können
            val rhinoCtx: RhinoContext = RhinoContext.enter()
            try {
                rhinoCtx.optimizationLevel = -1 // Android-kompatibel
                val scope: Scriptable = rhinoCtx.initStandardObjects()

                // Globale Helfer ins Scope injizieren
                ScriptableObject.putProperty(
                    scope,
                    "_nativeHttp",
                    RhinoContext.javaToJS(AddonHttpBridge(addonHttpClient, gson, addonHttpCache), scope)
                )
                ScriptableObject.putProperty(
                    scope,
                    "_nativeLog",
                    RhinoContext.javaToJS(AddonLogBridge(), scope)
                )
                rhinoCtx.evaluateString(scope, createHttpHelper(), "http_helper", 1, null)
                rhinoCtx.evaluateString(scope, script, addon.id, 1, null)

                // Argumente als JSON übergeben
                val argsJson = gson.toJson(args)
                val callJs = "JSON.stringify($functionName($argsJson));"
                val result = rhinoCtx.evaluateString(scope, callJs, "call", 1, null)

                val resultJson = result?.toString() ?: "{}"
                sanitizeAddonResult(gson.fromJson(resultJson, AddonResult::class.java)).also { addonResult ->
                    if (functionName != "getStreamLinks") {
                        // Cache auf max. 40 Einträge begrenzen (TV-Geräte haben wenig RAM)
                        if (addonResponseCache.size >= 40) {
                            val toRemove = addonResponseCache.keys.take(20)
                            toRemove.forEach { addonResponseCache.remove(it) }
                        }
                        addonResponseCache[cacheKey] = addonResult
                    }
                }
            } finally {
                RhinoContext.exit()
            }
        }
    }

    // ──────────────────────────────────────────────
    // JS-HTTP-Hilfsfunktionen (für Addon-Skripte)
    // ──────────────────────────────────────────────

    private fun createHttpHelper(): String = """
        function httpGet(url, headers) {
            return _nativeHttp.httpGet(url, JSON.stringify(headers || {}));
        }
        function httpPost(url, body, headers) {
            return _nativeHttp.httpPost(url, body == null ? "" : String(body), JSON.stringify(headers || {}));
        }
        function _log(msg) {
            if (typeof _nativeLog !== 'undefined') {
                _nativeLog.log(String(msg || ''));
            }
        }
    """.trimIndent()

    data class CachedHttpResponse(
        val body: String,
        val expiresAtMs: Long
    )

    @Keep
    class AddonHttpBridge(
        private val httpClient: OkHttpClient,
        private val gson: Gson,
        private val responseCache: ConcurrentHashMap<String, CachedHttpResponse>
    ) {
        @Keep
        fun httpGet(url: String, headersJson: String?): String {
            val cacheKey = buildCacheKey(url, headersJson)
            val now = System.currentTimeMillis()
            responseCache[cacheKey]?.takeIf { it.expiresAtMs > now }?.let { return it.body }
            val request = Request.Builder().url(url)
            parseHeaders(headersJson).forEach { (name, value) ->
                request.addHeader(name, value)
            }
            return httpClient.newCall(request.build()).execute().use { response ->
                if (!response.isSuccessful) error("HTTP ${response.code}")
                val body = response.body?.string().orEmpty()
                if (shouldCacheResponse(url, body)) {
                    // Abgelaufene Einträge bereinigen wenn Cache zu groß wird
                    if (responseCache.size >= 24) {
                        responseCache.entries.removeIf { it.value.expiresAtMs <= System.currentTimeMillis() }
                    }
                    if (responseCache.size >= 24) {
                        responseCache.keys.take(12).forEach { responseCache.remove(it) }
                    }
                    responseCache[cacheKey] = CachedHttpResponse(
                        body = body,
                        expiresAtMs = now + 90 * 1000L
                    )
                }
                body
            }
        }

        @Keep
        fun httpPost(url: String, body: String, headersJson: String?): String {
            val headers = parseHeaders(headersJson)
            val contentType = headers["Content-Type"] ?: "application/json; charset=utf-8"
            val request = Request.Builder()
                .url(url)
                .post(body.toRequestBody(contentType.toMediaTypeOrNull()))
            headers
                .filterKeys { !it.equals("Content-Type", ignoreCase = true) }
                .forEach { (name, value) -> request.addHeader(name, value) }

            return httpClient.newCall(request.build()).execute().use { response ->
                if (!response.isSuccessful) error("HTTP ${response.code}")
                response.body?.string().orEmpty()
            }
        }

        private fun parseHeaders(headersJson: String?): Map<String, String> {
            if (headersJson.isNullOrBlank()) return emptyMap()
            return runCatching {
                @Suppress("UNCHECKED_CAST")
                val raw = gson.fromJson(headersJson, Map::class.java) as? Map<Any?, Any?>
                raw.orEmpty()
                    .mapNotNull { (key, value) ->
                        val name = key?.toString()?.trim().orEmpty()
                        if (name.isEmpty()) null else name to (value?.toString() ?: "")
                    }
                    .toMap()
            }.getOrDefault(emptyMap())
        }

        private fun buildCacheKey(url: String, headersJson: String?): String {
            val headers = parseHeaders(headersJson)
                .toSortedMap(String.CASE_INSENSITIVE_ORDER)
                .entries
                .joinToString("&") { (name, value) -> "$name=$value" }
            return "$url|$headers"
        }

        private fun shouldCacheResponse(url: String, body: String): Boolean {
            if (body.isBlank() || body.length > 350_000) return false
            val lowerUrl = url.lowercase()
            val uncachedMarkers = listOf(
                "streamtape", "mixdrop", "m1xdrop", "dood", "myvidplay", "netu", "waaw",
                "hqq", "voe", "ok.ru", "mp4upload", "uqload", "streamwish", "filemoon",
                "vidhide", "streamhide", "upstream", "streamhub", "vidoza", "vidguard",
                "embed", "iframe"
            )
            return uncachedMarkers.none { lowerUrl.contains(it) }
        }
    }

    @Keep
    class AddonLogBridge {
        @Keep
        fun log(message: String) {
            Log.d("AddonJS", message)
        }
    }

    private fun sanitizeAddonResult(result: AddonResult?): AddonResult {
        if (result == null) return AddonResult()
        return AddonResult(
            categories = result.categories.map { category ->
                AddonCategory(
                    id = category.id.nullSafe(),
                    title = category.title.nullSafe(),
                    url = category.url.nullSafe(),
                    thumbnailUrl = category.thumbnailUrl.nullSafe()
                )
            },
            items = result.items.map { item ->
                AddonMediaItem(
                    id = item.id.nullSafe(),
                    title = item.title.nullSafe(),
                    description = item.description.nullSafe(),
                    thumbnailUrl = item.thumbnailUrl.nullSafe(),
                    backdropUrl = item.backdropUrl.nullSafe(),
                    streamUrl = item.streamUrl.nullSafe(),
                    type = item.type.nullSafe(default = "video"),
                    duration = item.duration,
                    year = item.year,
                    rating = item.rating,
                    isPlayable = item.isPlayable,
                    extras = item.extras.orEmpty()
                        .mapNotNull { (key, value) ->
                            val cleanKey = key.nullSafe()
                            if (cleanKey.isBlank()) null else cleanKey to value.nullSafe()
                        }
                        .toMap()
                )
            },
            nextPageUrl = result.nextPageUrl.nullSafe().ifBlank { null }
        )
    }

    private fun String?.nullSafe(default: String = ""): String = this ?: default

    private fun validateAddonScript(scriptFile: File): Result<Unit> = runCatching {
        val script = scriptFile.readText()
        val rhinoCtx = RhinoContext.enter()
        try {
            rhinoCtx.optimizationLevel = -1
            val scope: Scriptable = rhinoCtx.initStandardObjects()
            ScriptableObject.putProperty(
                scope,
                "_nativeHttp",
                RhinoContext.javaToJS(AddonHttpBridge(httpClient, gson, addonHttpCache), scope)
            )
            rhinoCtx.evaluateString(scope, createHttpHelper(), "http_helper", 1, null)
            rhinoCtx.evaluateString(scope, script, scriptFile.name, 1, null)

            val requiredFunctions = listOf("getCategories", "getItems", "getStreamLinks")
            requiredFunctions.forEach { functionName ->
                val value = ScriptableObject.getProperty(scope, functionName)
                if (value == ScriptableObject.NOT_FOUND) {
                    error("Pflichtfunktion fehlt: $functionName")
                }
            }
        } finally {
            RhinoContext.exit()
        }
    }

    private fun resolveEntryScript(addonDir: File, declaredPath: String): File {
        val sanitized = declaredPath.trim().removePrefix("./")
        val directFile = File(addonDir, sanitized)
        if (directFile.exists()) return directFile

        val fallbackCandidates = listOf("main.js", "addon.js", "index.js", "default.js")
            .map { File(addonDir, it) }
        fallbackCandidates.firstOrNull { it.exists() }?.let { return it }

        return addonDir.walkTopDown()
            .firstOrNull { it.isFile && it.extension.equals("js", ignoreCase = true) }
            ?: directFile
    }

    private fun readTextFromSource(source: String): String {
        val rawBytes = if (source.startsWith(ASSET_SCHEME)) {
            val assetPath = source.removePrefix(ASSET_SCHEME)
            context.assets.open(assetPath).use { it.readBytes() }
        } else {
            val response = httpClient.newCall(Request.Builder().url(source).build()).execute()
            response.body?.bytes() ?: error("Leere Antwort vom Server")
        }
        return decodeText(rawBytes)
    }

    private fun decodeText(rawBytes: ByteArray): String {
        val decodedBytes = if (
            rawBytes.size >= 2 &&
            rawBytes[0] == GZIP_MAGIC_1 &&
            rawBytes[1] == GZIP_MAGIC_2
        ) {
            GZIPInputStream(ByteArrayInputStream(rawBytes)).use { it.readBytes() }
        } else {
            rawBytes
        }
        return decodedBytes.toString(Charsets.UTF_8)
    }

    private fun parseJsonRepoManifest(body: String): AddonRepoManifest {
        val root = JsonParser.parseString(body).asJsonObject
        val repoName = root.stringOrDefault("name", "MediaCenter Repository")
        val repoDescription = root.stringOrDefault("description")
        val addons = root.getAsJsonArray("addons")
            ?.mapNotNull { element ->
                val obj = element as? JsonObject ?: return@mapNotNull null
                val id = obj.stringOrDefault("id")
                val name = obj.stringOrDefault("name")
                val downloadUrl = obj.stringOrDefault("downloadUrl")
                if (id.isBlank() || name.isBlank() || downloadUrl.isBlank()) return@mapNotNull null

                AddonManifest(
                    id = id,
                    name = name,
                    version = obj.stringOrDefault("version", "1.0.0"),
                    description = obj.stringOrDefault("description"),
                    author = obj.stringOrDefault("author"),
                    iconUrl = obj.stringOrDefault("iconUrl"),
                    type = obj.stringOrDefault("type", "video"),
                    downloadUrl = downloadUrl,
                    entryScript = obj.stringOrDefault("entryScript", "main.js"),
                    isAdult = obj.booleanOrDefault("isAdult"),
                    requires = obj.stringList("requires"),
                    provides = obj.stringList("provides"),
                    runtime = enumOrDefault(
                        obj.stringOrDefault("runtime"),
                        AddonRuntime.JAVASCRIPT
                    ),
                    supportLevel = enumOrDefault(
                        obj.stringOrDefault("supportLevel"),
                        AddonSupportLevel.NATIVE
                    ),
                    supportMessage = obj.stringOrDefault(
                        "supportMessage",
                        "Direkt in MediaCenter TV nutzbar."
                    )
                )
            }
            .orEmpty()

        return AddonRepoManifest(
            name = repoName,
            description = repoDescription,
            addons = addons
        )
    }

    private fun JsonObject.stringOrDefault(name: String, default: String = ""): String =
        get(name)?.takeUnless { it.isJsonNull }?.asString ?: default

    private fun JsonObject.booleanOrDefault(name: String, default: Boolean = false): Boolean =
        get(name)?.takeUnless { it.isJsonNull }?.asBoolean ?: default

    private fun JsonObject.stringList(name: String): List<String> =
        getAsJsonArray(name)?.mapNotNull { element ->
            element?.takeUnless { it.isJsonNull }?.asString?.trim()?.takeIf(String::isNotEmpty)
        }.orEmpty()

    private inline fun <reified T : Enum<T>> enumOrDefault(raw: String, default: T): T =
        runCatching { enumValueOf<T>(raw.trim().uppercase()) }.getOrDefault(default)

    private fun copyAssetDirectory(assetPath: String, outputDir: File) {
        val entries = context.assets.list(assetPath).orEmpty()
        if (entries.isEmpty()) {
            context.assets.open(assetPath).use { input ->
                outputDir.parentFile?.mkdirs()
                FileOutputStream(outputDir).use { output -> input.copyTo(output) }
            }
            return
        }

        outputDir.mkdirs()
        entries.forEach { child ->
            copyAssetDirectory("$assetPath/$child", File(outputDir, child))
        }
    }

    private fun buildCacheKey(addonId: String, functionName: String, args: Map<String, String>): String {
        val normalizedArgs = args.toSortedMap().entries.joinToString("&") { (key, value) -> "$key=$value" }
        return "$addonId::$functionName::$normalizedArgs"
    }

    private fun clearAddonCache(addonId: String) {
        addonResponseCache.keys.removeIf { it.startsWith("$addonId::") }
        scriptCache.keys.removeIf { it.contains(addonId) }
    }

    companion object {
        private const val ASSET_SCHEME = "asset://"
        private val GZIP_MAGIC_1 = 0x1f.toByte()
        private val GZIP_MAGIC_2 = 0x8b.toByte()
    }
}
