package com.mediacenter.tv.data.addon

import android.util.Xml
import com.mediacenter.tv.data.addon.model.AddonManifest
import com.mediacenter.tv.data.addon.model.AddonRepoManifest
import com.mediacenter.tv.data.addon.model.AddonRuntime
import com.mediacenter.tv.data.addon.model.AddonSupportLevel
import org.xmlpull.v1.XmlPullParser
import java.io.StringReader

/**
 * Leichter Parser fuer Kodi-kompatible addons.xml-Repositories.
 *
 * Er liest nur Metadaten, ZIP- und Asset-Pfade und klassifiziert Addons
 * nach ihrer Eignung fuer die schlanke MediaCenter-Runtime.
 */
object KodiRepoParser {

    fun parse(xml: String, repoBaseUrl: String): AddonRepoManifest {
        val addons = mutableListOf<AddonManifest>()
        var repoName = "Kodi Repository"
        var repoZipBaseUrl = repoBaseUrl.trimEnd('/')
        var repoArtBaseUrl = repoZipBaseUrl

        try {
            val parser = Xml.newPullParser()
            parser.setInput(StringReader(xml))

            var event = parser.eventType
            var currentAddon: KodiAddon? = null
            var inMetadata = false
            var inRepoDefinition = false
            var inAssets = false
            var inRequires = false
            var currentLang = ""
            var currentTextTag: String? = null
            var currentExtensionPoint: String? = null

            while (event != XmlPullParser.END_DOCUMENT) {
                when (event) {
                    XmlPullParser.START_TAG -> when (parser.name) {
                        "addon" -> {
                            currentAddon = KodiAddon(
                                id = parser.getAttributeValue(null, "id") ?: "",
                                name = parser.getAttributeValue(null, "name") ?: "",
                                version = parser.getAttributeValue(null, "version") ?: "1.0.0",
                                author = parser.getAttributeValue(null, "provider-name") ?: ""
                            )
                            if (currentAddon.id.startsWith("repository.")) {
                                repoName = currentAddon.name
                            }
                        }

                        "extension" -> {
                            val point = parser.getAttributeValue(null, "point") ?: ""
                            currentExtensionPoint = point
                            inMetadata = point == "xbmc.addon.metadata"
                            inRepoDefinition = currentAddon?.id?.startsWith("repository.") == true &&
                                point == "xbmc.addon.repository"
                            currentAddon = currentAddon?.let { addon ->
                                addon.copy(
                                    runtime = when {
                                        point.startsWith("xbmc.python") || point == "xbmc.service" -> AddonRuntime.KODI_PYTHON
                                        else -> addon.runtime
                                    },
                                    entryScript = parser.getAttributeValue(null, "library")
                                        ?: addon.entryScript,
                                    extensionPoints = addon.extensionPoints + point
                                )
                            }
                        }

                        "requires" -> inRequires = true

                        "import" -> {
                            val addon = currentAddon
                            if (inRequires && addon != null) {
                                val dependencyId = parser.getAttributeValue(null, "addon")?.trim().orEmpty()
                                if (dependencyId.isNotEmpty()) {
                                    currentAddon = addon.copy(
                                        requires = addon.requires + dependencyId
                                    )
                                }
                            }
                        }

                        "summary", "description" -> {
                            currentLang = parser.getAttributeValue(null, "lang") ?: ""
                            currentTextTag = parser.name
                        }

                        "assets" -> if (inMetadata) inAssets = true
                        "icon" -> if (inAssets) currentTextTag = parser.name
                        "provides" -> if (currentExtensionPoint != null) currentTextTag = parser.name
                        "datadir", "artdir" -> if (inRepoDefinition) currentTextTag = parser.name
                    }

                    XmlPullParser.TEXT -> {
                        val text = parser.text?.trim() ?: ""
                        val addon = currentAddon
                        if (inMetadata && text.isNotEmpty() && addon != null) {
                            if (addon.description.isEmpty() ||
                                currentLang.startsWith("en") || currentLang.isEmpty()
                            ) {
                                when (currentTextTag) {
                                    "summary", "description" -> if (addon.description.isEmpty()) {
                                        currentAddon = addon.copy(description = text)
                                    }
                                }
                            }
                        }

                        if (currentTextTag == "icon" && text.isNotEmpty() && addon != null) {
                            currentAddon = addon.copy(iconPath = text)
                        }

                        if (currentTextTag == "provides" && text.isNotEmpty() && addon != null) {
                            currentAddon = addon.copy(
                                provides = addon.provides + text
                                    .split(",", " ", "\n", "\t")
                                    .mapNotNull { it.trim().takeIf(String::isNotEmpty) }
                            )
                        }

                        if (inRepoDefinition && currentTextTag == "datadir" && text.isNotEmpty()) {
                            repoZipBaseUrl = text.trimEnd('/')
                        }

                        if (inRepoDefinition && currentTextTag == "artdir" && text.isNotEmpty()) {
                            repoArtBaseUrl = text.trimEnd('/')
                        }
                    }

                    XmlPullParser.END_TAG -> when (parser.name) {
                        "summary", "description", "datadir", "artdir", "icon", "provides" -> {
                            currentTextTag = null
                        }

                        "assets" -> inAssets = false
                        "requires" -> inRequires = false

                        "extension" -> {
                            inMetadata = false
                            inRepoDefinition = false
                            currentExtensionPoint = null
                        }

                        "addon" -> {
                            val addon = currentAddon
                            if (addon != null &&
                                addon.id.isNotEmpty() &&
                                !addon.id.startsWith("repository.") &&
                                addon.id.startsWith("plugin.")
                            ) {
                                val supportLevel = classify(addon)
                                val zipBase = repoZipBaseUrl.trimEnd('/')
                                addons += AddonManifest(
                                    id = addon.id,
                                    name = addon.name,
                                    version = addon.version,
                                    description = addon.description,
                                    author = addon.author,
                                    iconUrl = resolveIconUrl(addon, repoArtBaseUrl, repoZipBaseUrl),
                                    type = detectType(addon),
                                    downloadUrl = "$zipBase/${addon.id}/${addon.id}-${addon.version}.zip",
                                    entryScript = addon.entryScript,
                                    isAdult = ADULT_KEYWORDS.any { keyword ->
                                        addon.id.contains(keyword, ignoreCase = true) ||
                                            addon.name.contains(keyword, ignoreCase = true)
                                    },
                                    requires = addon.requires.distinct(),
                                    provides = addon.provides.distinct(),
                                    runtime = addon.runtime,
                                    supportLevel = supportLevel,
                                    supportMessage = buildSupportMessage(addon, supportLevel)
                                )
                            }

                            currentAddon = null
                            inMetadata = false
                            inRepoDefinition = false
                            inAssets = false
                            inRequires = false
                            currentTextTag = null
                            currentExtensionPoint = null
                        }
                    }
                }
                event = parser.next()
            }
        } catch (_: Exception) {
            // Parser-Fehler tolerieren und bereits gefundene Addons zurueckgeben.
        }

        return AddonRepoManifest(
            name = repoName,
            description = "Kodi-kompatibles Repository",
            addons = addons
        )
    }

    fun isXml(content: String): Boolean =
        content.trimStart().startsWith("<?xml") || content.trimStart().startsWith("<addons")

    private fun detectType(addon: KodiAddon): String {
        val provides = addon.provides.map { it.lowercase() }
        return when {
            provides.any { it.contains("audio") } -> "audio"
            provides.any { it.contains("image") } -> "image"
            provides.any { it.contains("video") } -> "video"
            addon.id.contains("video", ignoreCase = true) || addon.id.contains("stream", ignoreCase = true) -> "video"
            addon.id.contains("audio", ignoreCase = true) || addon.id.contains("music", ignoreCase = true) -> "audio"
            else -> "universal"
        }
    }

    private fun resolveIconUrl(
        addon: KodiAddon,
        repoArtBaseUrl: String,
        repoZipBaseUrl: String
    ): String {
        if (addon.iconPath.startsWith("http://") || addon.iconPath.startsWith("https://")) {
            return addon.iconPath
        }

        val assetBase = repoArtBaseUrl.ifBlank { repoZipBaseUrl }.trimEnd('/')
        val relativeIcon = addon.iconPath.trim().removePrefix("/")
        return if (relativeIcon.isNotEmpty()) {
            "$assetBase/${addon.id}/$relativeIcon"
        } else {
            "${repoZipBaseUrl.trimEnd('/')}/${addon.id}/icon.png"
        }
    }

    private fun classify(addon: KodiAddon): AddonSupportLevel {
        if (addon.runtime == AddonRuntime.JAVASCRIPT) {
            return AddonSupportLevel.NATIVE
        }

        val extensionPoints = addon.extensionPoints.map { it.lowercase() }
        val dependencies = addon.requires.map { it.lowercase() }
        val hasService = extensionPoints.any { it == "xbmc.service" || it == "xbmc.python.script" }
        val hasPluginSource = extensionPoints.any { it == "xbmc.python.pluginsource" }
        val hasBlockingDependency = dependencies.any { dependency ->
            BLOCKING_DEPENDENCY_HINTS.any { blocker -> dependency.contains(blocker) }
        }
        val lightweightDependenciesOnly = dependencies.all { dependency ->
            LIGHTWEIGHT_DEPENDENCY_PREFIXES.any { prefix -> dependency.startsWith(prefix) }
        }

        return if (
            addon.runtime == AddonRuntime.KODI_PYTHON &&
            hasPluginSource &&
            !hasService &&
            !hasBlockingDependency &&
            lightweightDependenciesOnly
        ) {
            AddonSupportLevel.ADAPTER_CANDIDATE
        } else {
            AddonSupportLevel.UNSUPPORTED
        }
    }

    private fun buildSupportMessage(
        addon: KodiAddon,
        supportLevel: AddonSupportLevel
    ): String {
        return when (supportLevel) {
            AddonSupportLevel.NATIVE ->
                "Direkt in MediaCenter TV nutzbar."

            AddonSupportLevel.ADAPTER_CANDIDATE ->
                "Kodi-Python-Quelle mit ueberschaubaren Abhaengigkeiten. Ein gezielter, leichter Adapter ist dafuer moeglich, aktuell aber noch nicht eingebaut."

            AddonSupportLevel.UNSUPPORTED -> {
                val reasons = buildList {
                    if (addon.extensionPoints.any { it == "xbmc.service" || it == "xbmc.python.script" }) {
                        add("Kodi-Dienste im Hintergrund")
                    }
                    val blockers = addon.requires.filter { dependency ->
                        BLOCKING_DEPENDENCY_HINTS.any { blocker -> dependency.contains(blocker, ignoreCase = true) }
                    }
                    if (blockers.isNotEmpty()) {
                        add(blockers.take(3).joinToString(", "))
                    }
                }

                if (reasons.isEmpty()) {
                    "Benoetigt die Kodi-Python-Runtime. Diese bleibt bewusst draussen, damit die App schlank und schnell bleibt."
                } else {
                    "Benoetigt die Kodi-Python-Runtime sowie ${reasons.joinToString(" und ")}. Diese Schicht bleibt bewusst draussen, damit die App schlank und schnell bleibt."
                }
            }
        }
    }

    private data class KodiAddon(
        val id: String,
        val name: String,
        val version: String,
        val author: String,
        val description: String = "",
        val entryScript: String = "default.py",
        val iconPath: String = "",
        val requires: List<String> = emptyList(),
        val provides: List<String> = emptyList(),
        val extensionPoints: List<String> = emptyList(),
        val runtime: AddonRuntime = AddonRuntime.UNKNOWN
    )

    private val ADULT_KEYWORDS = listOf(
        "cumination", "whitecream", "adult", "xxx", "porn",
        "brazzers", "xnxx", "xvideos", "pornhub"
    )

    private val LIGHTWEIGHT_DEPENDENCY_PREFIXES = listOf(
        "xbmc.python",
        "xbmc.addon",
        "script.module.requests",
        "script.module.certifi",
        "script.module.six",
        "script.module.future",
        "script.module.simplejson"
    )

    private val BLOCKING_DEPENDENCY_HINTS = listOf(
        "resolveurl",
        "urlresolver",
        "inputstream",
        "pyxbmct",
        "xbmcswift",
        "routing",
        "kodi-six"
    )
}
