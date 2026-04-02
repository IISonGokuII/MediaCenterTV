package com.mediacenter.tv.ui.addons

import android.os.SystemClock
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mediacenter.tv.data.addon.AddonManager
import com.mediacenter.tv.data.addon.model.AddonCategory
import com.mediacenter.tv.data.addon.model.AddonMediaItem
import com.mediacenter.tv.data.db.dao.FavoritePerformerDao
import com.mediacenter.tv.data.db.dao.SearchHistoryDao
import com.mediacenter.tv.data.favorite.FavoritePerformer
import com.mediacenter.tv.data.search.SearchHistoryEntry
import com.mediacenter.tv.util.AppLogger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PerformerContextMenuState(
    val itemTitle: String = "",
    val provider: String = "",
    val performerName: String = "",
    val performerUrl: String = "",
    val searchUrl: String = "",
    val thumbnailUrl: String = "",
    val isFavorite: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val openedAtMs: Long = 0L
) {
    val canOpen: Boolean
        get() = performerUrl.isNotBlank() || searchUrl.isNotBlank()

    val primaryActionLabel: String
        get() = if (performerUrl.isNotBlank()) "Profil oeffnen" else "Darsteller suchen"
}

data class AddonBrowserUiState(
    val addonId: String = "",
    val addonTitle: String = "",
    val headerTitle: String = "",
    val categories: List<AddonCategory> = emptyList(),
    val items: List<AddonMediaItem> = emptyList(),
    val isLoading: Boolean = false,
    val isResolving: Boolean = false,
    val error: String? = null,
    val canGoBackInsideAddon: Boolean = false,
    val currentProvider: String = "",
    val searchHistory: List<SearchHistoryEntry> = emptyList(),
    val favoritePerformers: List<FavoritePerformer> = emptyList(),
    val performerContextMenu: PerformerContextMenuState? = null
)

private data class AddonPathNode(
    val title: String,
    val args: Map<String, String>,
    val functionName: String = "getItems"
)

private data class PerformerContext(
    val provider: String = "",
    val performerName: String = "",
    val performerUrl: String = "",
    val searchUrl: String = "",
    val thumbnailUrl: String = "",
    val itemTitle: String = ""
) {
    fun hasTarget(): Boolean =
        performerName.isNotBlank() || performerUrl.isNotBlank() || searchUrl.isNotBlank()
}

@HiltViewModel
class AddonBrowserViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val addonManager: AddonManager,
    private val favoritePerformerDao: FavoritePerformerDao,
    private val searchHistoryDao: SearchHistoryDao
) : ViewModel() {

    private val addonId: String = savedStateHandle["addonId"] ?: ""
    private val addonTitle: String = savedStateHandle["title"] ?: "Addon"

    private val _state = MutableStateFlow(
        AddonBrowserUiState(
            addonId = addonId,
            addonTitle = addonTitle,
            headerTitle = addonTitle
        )
    )
    val state: StateFlow<AddonBrowserUiState> = _state.asStateFlow()

    private val pathStack = mutableListOf<AddonPathNode>()
    private var allFavoritePerformers: List<FavoritePerformer> = emptyList()

    init {
        observeFavoritePerformers()
        loadRoot()
    }

    fun loadRoot() {
        pathStack.clear()
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    headerTitle = addonTitle,
                    canGoBackInsideAddon = false,
                    currentProvider = "",
                    searchHistory = it.searchHistory,
                    favoritePerformers = it.favoritePerformers,
                    performerContextMenu = null
                )
            }
            val result = addonManager.executeAddon(addonId, "getCategories")
            result.fold(
                onSuccess = { addonResult ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            categories = addonResult.categories,
                            items = addonResult.items,
                            headerTitle = addonTitle,
                            canGoBackInsideAddon = false,
                            currentProvider = "",
                            searchHistory = it.searchHistory,
                            favoritePerformers = it.favoritePerformers
                        )
                    }
                    loadSearchHistory("")
                    refreshFavoritePerformers()
                },
                onFailure = { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            categories = emptyList(),
                            items = emptyList(),
                            error = error.message ?: "Addon konnte nicht geladen werden.",
                            currentProvider = "",
                            searchHistory = it.searchHistory,
                            favoritePerformers = it.favoritePerformers
                        )
                    }
                    loadSearchHistory("")
                    refreshFavoritePerformers()
                }
            )
        }
    }

    fun openCategory(category: AddonCategory) {
        AppLogger.i("AddonBrowser", "Kategorie oeffnen: addon='$addonId' title='${category.title}' url='${category.url.take(180)}'")
        val args = buildMap {
            if (category.id.isNotEmpty()) put("id", category.id)
            if (category.url.isNotEmpty()) put("url", category.url)
            if (category.title.isNotEmpty()) put("title", category.title)
        }
        pathStack += AddonPathNode(category.title.ifEmpty { addonTitle }, args, "getItems")
        loadItems(args, category.title.ifEmpty { addonTitle })
    }

    fun openFolder(item: AddonMediaItem) {
        AppLogger.i("AddonBrowser", "Ordner oeffnen: addon='$addonId' title='${item.title}' provider='${item.extras["provider"].orEmpty()}' url='${item.extras["url"].orEmpty().ifBlank { item.extras["pageUrl"].orEmpty() }.take(180)}'")
        val args = buildArgsFromItem(item)
        pathStack += AddonPathNode(item.title, args, "getItems")
        loadItems(args, item.title)
    }

    fun openFavoritePerformer(favoritePerformer: FavoritePerformer) {
        val targetUrl = favoritePerformer.performerUrl.ifBlank { favoritePerformer.searchUrl }
        if (targetUrl.isBlank()) {
            _state.update { it.copy(error = "Kein Profil fuer den Favoriten gefunden.") }
            return
        }

        val args = buildMap {
            put("provider", favoritePerformer.provider)
            put("url", targetUrl)
            put("title", favoritePerformer.performerName)
            put("performerName", favoritePerformer.performerName)
            if (favoritePerformer.thumbnailUrl.isNotBlank()) {
                put("performerThumbnailUrl", favoritePerformer.thumbnailUrl)
            }
            if (favoritePerformer.searchUrl.isNotBlank()) {
                put("searchUrl", favoritePerformer.searchUrl)
            }
        }
        pathStack += AddonPathNode(favoritePerformer.performerName, args, "getItems")
        loadItems(args, favoritePerformer.performerName)
    }

    fun searchCurrentProvider(query: String) {
        searchCurrentProvider(query, _state.value.currentProvider)
    }

    fun reopenSearch(entry: SearchHistoryEntry) {
        searchCurrentProvider(entry.query, entry.provider)
    }

    private fun searchCurrentProvider(query: String, providerOverride: String) {
        val trimmedQuery = query.trim()
        val provider = providerOverride.ifBlank { _state.value.currentProvider }
        if (trimmedQuery.isBlank()) {
            _state.update { it.copy(error = "Bitte einen Suchbegriff eingeben.") }
            return
        }
        if (provider.isBlank()) {
            _state.update { it.copy(error = "Suche ist erst innerhalb einer Cumination-Quelle verfuegbar.") }
            return
        }

        val args = buildMap {
            put("provider", provider)
            put("query", trimmedQuery)
            put("searchQuery", trimmedQuery)
            put("title", "Suche: $trimmedQuery")
        }
        val title = "Suche: $trimmedQuery"
        AppLogger.i("AddonBrowser", "Suche: addon='$addonId' provider='$provider' query='$trimmedQuery'")
        pathStack += AddonPathNode(title, args, "search")
        recordSearchQuery(provider, trimmedQuery)
        executeAddonFunction("search", args, title, provider)
    }

    fun onBackInsideAddon(): Boolean {
        if (pathStack.isEmpty()) return false
        AppLogger.d("AddonBrowser", "Intern zurueck: addon='$addonId' stackBefore=${pathStack.size}")
        pathStack.removeAt(pathStack.lastIndex)
        dismissPerformerContextMenu()
        if (pathStack.isEmpty()) {
            loadRoot()
        } else {
            val node = pathStack.last()
            executeAddonFunction(
                functionName = node.functionName,
                args = node.args,
                title = node.title,
                provider = detectProvider(node.args)
            )
        }
        return true
    }

    fun resolvePlayableItem(item: AddonMediaItem, onResolved: (String, String) -> Unit) {
        if (item.streamUrl.isNotBlank()) {
            AppLogger.i("AddonBrowser", "Direkter Stream ohne Resolver: title='${item.title}' url='${item.streamUrl.take(180)}'")
            onResolved(item.streamUrl, item.title)
            return
        }

        viewModelScope.launch {
            val args = buildArgsFromItem(item)
            val provider = detectProvider(args)
            AppLogger.i(
                "Resolver",
                "Resolverstart: addon='$addonId' provider='$provider' title='${item.title}' page='${args["pageUrl"].orEmpty().ifBlank { args["url"].orEmpty() }.take(180)}' hoster='${args["hosterUrl"].orEmpty().take(180)}'"
            )
            _state.update { it.copy(isResolving = true, error = null) }
            val result = addonManager.executeAddon(addonId, "getStreamLinks", args)
            result.fold(
                onSuccess = { addonResult ->
                    val playable = addonResult.items.firstOrNull { it.streamUrl.isNotBlank() }
                    if (playable != null) {
                        AppLogger.i(
                            "Resolver",
                            "Resolver erfolgreich: provider='$provider' title='${item.title}' resolved='${playable.streamUrl.take(180)}'"
                        )
                        _state.update { it.copy(isResolving = false) }
                        onResolved(playable.streamUrl, item.title.ifEmpty { playable.title })
                    } else {
                        val diagnosticMessage = addonResult.items
                            .mapNotNull { streamItem ->
                                streamItem.extras["resolverError"]
                                    ?.ifBlank { null }
                                    ?: streamItem.description.takeIf { description ->
                                        description.startsWith("Resolver:", ignoreCase = true)
                                    }
                            }
                            .firstOrNull()
                        AppLogger.w(
                            "Resolver",
                            "Resolver ohne Stream: provider='$provider' title='${item.title}' detail='${(diagnosticMessage ?: "Kein abspielbarer Stream gefunden.").take(220)}'"
                        )
                        _state.update {
                            it.copy(
                                isResolving = false,
                                error = diagnosticMessage ?: "Kein abspielbarer Stream gefunden."
                            )
                        }
                    }
                },
                onFailure = { error ->
                    AppLogger.e("Resolver", "Resolver fehlgeschlagen fuer '${item.title}': ${error.message}", error)
                    _state.update {
                        it.copy(
                            isResolving = false,
                            error = error.message ?: "Stream konnte nicht aufgeloest werden."
                        )
                    }
                }
            )
        }
    }

    fun openPerformerContextMenu(item: AddonMediaItem) {
        val args = buildArgsFromItem(item)
        val immediateContext = performerContextFromArgs(args, item.title, item.thumbnailUrl)
        if (immediateContext.hasTarget()) {
            showResolvedContextMenu(immediateContext)
            return
        }
        if (addonId != "plugin.video.cumination") {
            _state.update {
                it.copy(error = "Darstellerinnen-Menue ist aktuell fuer Cumination verfuegbar.")
            }
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    performerContextMenu = PerformerContextMenuState(
                        itemTitle = item.title,
                        provider = detectProvider(args),
                        thumbnailUrl = item.thumbnailUrl,
                        isLoading = true,
                        openedAtMs = SystemClock.elapsedRealtime()
                    ),
                    error = null
                )
            }

            val result = addonManager.executeAddon(addonId, "getContextItems", args)
            result.fold(
                onSuccess = { addonResult ->
                    val contextItem = addonResult.items.firstOrNull()
                    val resolvedContext = performerContextFromArgs(
                        args = contextItem?.let(::buildArgsFromItem).orEmpty(),
                        fallbackTitle = item.title,
                        fallbackThumbnail = contextItem?.thumbnailUrl ?: item.thumbnailUrl
                    )
                    if (resolvedContext.hasTarget()) {
                        showResolvedContextMenu(resolvedContext)
                    } else {
                        _state.update {
                            it.copy(
                                performerContextMenu = PerformerContextMenuState(
                                    itemTitle = item.title,
                                    provider = detectProvider(args),
                                    thumbnailUrl = item.thumbnailUrl,
                                    errorMessage = "Keine Darstellerin oder Profilseite gefunden.",
                                    openedAtMs = SystemClock.elapsedRealtime()
                                )
                            )
                        }
                    }
                },
                onFailure = { error ->
                    _state.update {
                        it.copy(
                            performerContextMenu = PerformerContextMenuState(
                                itemTitle = item.title,
                                provider = detectProvider(args),
                                thumbnailUrl = item.thumbnailUrl,
                                errorMessage = error.message ?: "Kontext konnte nicht geladen werden.",
                                openedAtMs = SystemClock.elapsedRealtime()
                            )
                        )
                    }
                }
            )
        }
    }

    fun dismissPerformerContextMenu() {
        _state.update { it.copy(performerContextMenu = null) }
    }

    fun toggleCurrentPerformerFavorite() {
        val menu = _state.value.performerContextMenu ?: return
        val favorite = menu.toFavoritePerformer() ?: return

        viewModelScope.launch {
            if (menu.isFavorite) {
                favoritePerformerDao.delete(
                    addonId = favorite.addonId,
                    provider = favorite.provider,
                    performerKey = favorite.performerKey
                )
            } else {
                favoritePerformerDao.upsert(favorite)
            }
            _state.update {
                it.copy(
                    performerContextMenu = it.performerContextMenu?.copy(isFavorite = !menu.isFavorite)
                )
            }
        }
    }

    fun openCurrentPerformer() {
        val menu = _state.value.performerContextMenu ?: return
        val targetUrl = menu.performerUrl.ifBlank { menu.searchUrl }
        if (targetUrl.isBlank()) {
            _state.update { it.copy(error = "Kein Profil oder Suchziel fuer die Darstellerin gefunden.") }
            return
        }

        AppLogger.i("AddonBrowser", "Performer oeffnen: provider='${menu.provider}' performer='${menu.performerName}' url='${targetUrl.take(180)}'")
        dismissPerformerContextMenu()
        val args = buildMap {
            put("provider", menu.provider.ifBlank { _state.value.currentProvider })
            put("url", targetUrl)
            put("title", menu.performerName.ifBlank { menu.itemTitle })
            if (menu.performerName.isNotBlank()) put("performerName", menu.performerName)
            if (menu.thumbnailUrl.isNotBlank()) put("performerThumbnailUrl", menu.thumbnailUrl)
            if (menu.searchUrl.isNotBlank()) put("searchUrl", menu.searchUrl)
        }
        val title = menu.performerName.ifBlank { menu.itemTitle.ifBlank { "Profil" } }
        pathStack += AddonPathNode(title, args, "getItems")
        loadItems(args, title)
    }

    fun dismissError() {
        _state.update { it.copy(error = null) }
    }

    private fun observeFavoritePerformers() {
        viewModelScope.launch {
            favoritePerformerDao.observeByAddon(addonId).collect { favorites ->
                allFavoritePerformers = favorites
                refreshFavoritePerformers()
                refreshContextFavoriteState()
            }
        }
    }

    private fun showResolvedContextMenu(context: PerformerContext) {
        _state.update {
            it.copy(
                performerContextMenu = PerformerContextMenuState(
                    itemTitle = context.itemTitle,
                    provider = context.provider.ifBlank { it.currentProvider },
                    performerName = context.performerName,
                    performerUrl = context.performerUrl,
                    searchUrl = context.searchUrl,
                    thumbnailUrl = context.thumbnailUrl,
                    isFavorite = isFavorite(context),
                    openedAtMs = SystemClock.elapsedRealtime()
                )
            )
        }
    }

    private fun refreshFavoritePerformers() {
        val provider = _state.value.currentProvider
        val visibleFavorites = if (provider.isBlank()) {
            if (addonId == "plugin.video.cumination") allFavoritePerformers else emptyList()
        } else {
            allFavoritePerformers.filter { it.provider == provider }
        }

        _state.update {
            it.copy(favoritePerformers = visibleFavorites)
        }
    }

    private fun refreshContextFavoriteState() {
        _state.update { current ->
            val menu = current.performerContextMenu ?: return@update current
            current.copy(
                performerContextMenu = menu.copy(
                    isFavorite = isFavorite(
                        PerformerContext(
                            provider = menu.provider,
                            performerName = menu.performerName,
                            performerUrl = menu.performerUrl,
                            searchUrl = menu.searchUrl
                        )
                    )
                )
            )
        }
    }

    private fun isFavorite(context: PerformerContext): Boolean {
        val performerKey = buildPerformerKey(
            performerUrl = context.performerUrl,
            performerName = context.performerName,
            searchUrl = context.searchUrl
        )
        if (performerKey.isBlank()) return false

        return allFavoritePerformers.any {
            it.provider == context.provider.ifBlank { _state.value.currentProvider } &&
                it.performerKey == performerKey
        }
    }

    private fun loadItems(
        args: Map<String, String>,
        title: String
    ) {
        executeAddonFunction(
            functionName = "getItems",
            args = args,
            title = title,
            provider = detectProvider(args)
        )
    }

    private fun executeAddonFunction(
        functionName: String,
        args: Map<String, String>,
        title: String,
        provider: String
    ) {
        viewModelScope.launch {
            AppLogger.d(
                "AddonBrowser",
                "Addon-Funktion: addon='$addonId' fn='$functionName' title='$title' provider='$provider' args='${args.entries.joinToString(limit = 8) { "${it.key}=${it.value.take(80)}" }}'"
            )
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    headerTitle = title,
                    categories = emptyList(),
                    items = emptyList(),
                    canGoBackInsideAddon = pathStack.isNotEmpty(),
                    currentProvider = provider,
                    favoritePerformers = it.favoritePerformers,
                    performerContextMenu = null
                )
            }
            refreshFavoritePerformers()
            val result = addonManager.executeAddon(addonId, functionName, args)
            result.fold(
                onSuccess = { addonResult ->
                    AppLogger.d(
                        "AddonBrowser",
                        "Addon-Ergebnis: fn='$functionName' provider='$provider' categories=${addonResult.categories.size} items=${addonResult.items.size} next='${addonResult.nextPageUrl.orEmpty().take(140)}'"
                    )
                    _state.update {
                        it.copy(
                            isLoading = false,
                            headerTitle = title,
                            categories = addonResult.categories,
                            items = prependCuminationSearchShortcut(addonResult.items, provider),
                            canGoBackInsideAddon = pathStack.isNotEmpty(),
                            currentProvider = provider
                        )
                    }
                    loadSearchHistory(provider)
                    refreshFavoritePerformers()
                },
                onFailure = { error ->
                    AppLogger.e("AddonBrowser", "Addon-Funktion fehlgeschlagen: fn='$functionName' provider='$provider' title='$title' error='${error.message}'", error)
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.message ?: "Inhalte konnten nicht geladen werden.",
                            canGoBackInsideAddon = pathStack.isNotEmpty(),
                            currentProvider = provider
                        )
                    }
                    loadSearchHistory(provider)
                    refreshFavoritePerformers()
                }
            )
        }
    }

    private fun buildArgsFromItem(item: AddonMediaItem): Map<String, String> = buildMap {
        if (item.id.isNotEmpty()) put("id", item.id)
        if (item.title.isNotEmpty()) put("title", item.title)
        if (item.streamUrl.isNotEmpty()) put("streamUrl", item.streamUrl)
        if (item.thumbnailUrl.isNotEmpty()) put("thumbnailUrl", item.thumbnailUrl)
        item.extras.forEach { (key, value) ->
            if (key.isNotBlank() && value.isNotBlank()) put(key, value)
        }
    }

    private fun detectProvider(args: Map<String, String>): String {
        val provider = args["provider"].orEmpty()
        if (provider.isNotBlank()) return provider

        val rawUrl = args["url"].orEmpty().ifBlank {
            args["pageUrl"].orEmpty()
        }
        return when {
            rawUrl.contains("xvideos.com", ignoreCase = true) -> "xvideos"
            rawUrl.contains("xnxx.com", ignoreCase = true) -> "xnxx"
            rawUrl.contains("borntobefuck.com", ignoreCase = true) -> "btbf"
            rawUrl.contains("camcaps.tv", ignoreCase = true) -> "camcaps"
            rawUrl.contains("xmoviesforyou.com", ignoreCase = true) -> "xmovies"
            rawUrl.contains("sxyprn.com", ignoreCase = true) -> "sxyprn"
            rawUrl.contains("pornhoarder.tv", ignoreCase = true) -> "pornhoarder"
            rawUrl.contains("hornysimp.com", ignoreCase = true) -> "hornysimp"
            rawUrl.contains("hornyfanz.com", ignoreCase = true) -> "hornysimp"
            rawUrl.contains("porntrex.tv", ignoreCase = true) -> "porntrex"
            rawUrl.contains("porntrex.com", ignoreCase = true) -> "porntrex"
            rawUrl.contains("ptx.cdntrex.com", ignoreCase = true) -> "porntrex"
            rawUrl.contains("hornyfap.tv", ignoreCase = true) -> "hornyfap"
            rawUrl.contains("thothd.com", ignoreCase = true) -> "thothd"
            rawUrl.contains("erothots.co", ignoreCase = true) -> "erothots"
            rawUrl.contains("erothots.com", ignoreCase = true) -> "erothots"
            rawUrl.contains("erothots1.com", ignoreCase = true) -> "erothots"
            rawUrl.contains("pimpbunny.com", ignoreCase = true) -> "pimpbunny"
            args["id"] == "xvideos" -> "xvideos"
            args["id"] == "xnxx" -> "xnxx"
            args["id"] == "btbf" -> "btbf"
            args["id"] == "camcaps" -> "camcaps"
            args["id"] == "xmovies" -> "xmovies"
            args["id"] == "sxyprn" -> "sxyprn"
            args["id"] == "pornhoarder" -> "pornhoarder"
            args["id"] == "hornysimp" -> "hornysimp"
            args["id"] == "porntrex" -> "porntrex"
            args["id"] == "porntrex4k" -> "porntrex4k"
            args["id"] == "hornyfap" -> "hornyfap"
            args["id"] == "thothd" -> "thothd"
            args["id"] == "erothots" -> "erothots"
            args["id"] == "pimpbunny" -> "pimpbunny"
            else -> _state.value.currentProvider
        }
    }

    private fun performerContextFromArgs(
        args: Map<String, String>,
        fallbackTitle: String = "",
        fallbackThumbnail: String = ""
    ): PerformerContext {
        val provider = detectProvider(args)
        val performerName = firstNonBlank(
            args["performerName"],
            args["actorName"],
            args["modelName"],
            args["uploaderName"],
            args["channelName"],
            args["profileName"]
        )
        val performerUrl = firstNonBlank(
            args["performerUrl"],
            args["actorUrl"],
            args["modelUrl"],
            args["profileUrl"],
            args["uploaderUrl"]
        )
        val searchUrl = firstNonBlank(
            args["searchUrl"],
            if (performerUrl.isBlank()) args["fallbackSearchUrl"] else ""
        )
        val thumbnailUrl = firstNonBlank(
            args["performerThumbnailUrl"],
            args["actorThumbnailUrl"],
            args["modelThumbnailUrl"],
            args["profileThumbnailUrl"],
            fallbackThumbnail
        )

        return PerformerContext(
            provider = provider,
            performerName = performerName,
            performerUrl = performerUrl,
            searchUrl = searchUrl,
            thumbnailUrl = thumbnailUrl,
            itemTitle = firstNonBlank(args["title"], fallbackTitle)
        )
    }

    private fun PerformerContextMenuState.toFavoritePerformer(): FavoritePerformer? {
        val performerKey = buildPerformerKey(
            performerUrl = performerUrl,
            performerName = performerName,
            searchUrl = searchUrl
        )
        if (performerKey.isBlank()) return null

        return FavoritePerformer(
            addonId = addonId,
            provider = provider.ifBlank { _state.value.currentProvider },
            performerKey = performerKey,
            performerName = performerName.ifBlank { itemTitle },
            performerUrl = performerUrl,
            searchUrl = searchUrl,
            thumbnailUrl = thumbnailUrl
        )
    }

    private fun buildPerformerKey(
        performerUrl: String,
        performerName: String,
        searchUrl: String
    ): String {
        return when {
            performerUrl.isNotBlank() -> performerUrl.trim().lowercase()
            searchUrl.isNotBlank() -> searchUrl.trim().lowercase()
            performerName.isNotBlank() -> performerName.trim().lowercase()
            else -> ""
        }
    }

    private fun firstNonBlank(vararg values: String?): String =
        values.firstOrNull { !it.isNullOrBlank() }?.orEmpty().orEmpty()

    private fun recordSearchQuery(provider: String, query: String) {
        if (provider.isBlank() || query.isBlank()) return

        viewModelScope.launch {
            searchHistoryDao.upsert(
                SearchHistoryEntry(
                    key = "$addonId|$provider|${query.trim().lowercase()}",
                    addonId = addonId,
                    provider = provider,
                    query = query.trim(),
                    updatedAt = System.currentTimeMillis()
                )
            )
            loadSearchHistory(provider)
        }
    }

    private fun loadSearchHistory(provider: String) {
        viewModelScope.launch {
            val entries = searchHistoryDao
                .recentByAddon(addonId)
                .distinctBy { it.query.trim().lowercase() }
                .take(12)
            _state.update { current ->
                if (provider.isNotBlank() && current.currentProvider != provider) {
                    current
                } else {
                    current.copy(searchHistory = entries)
                }
            }
        }
    }

    private fun prependCuminationSearchShortcut(
        items: List<AddonMediaItem>,
        provider: String
    ): List<AddonMediaItem> {
        if (addonId != "plugin.video.cumination" || provider.isBlank()) {
            return items
        }
        if (items.any { it.extras["action"] == "search_prompt" }) {
            return items
        }

        val label = cuminationProviderLabel(provider)
        val shortcut = AddonMediaItem(
            id = "search_shortcut_$provider",
            title = "$label durchsuchen",
            description = "Suche direkt in dieser Quelle oeffnen.",
            type = "folder",
            isPlayable = false,
            extras = mapOf(
                "action" to "search_prompt",
                "provider" to provider
            )
        )
        return listOf(shortcut) + items
    }

    private fun cuminationProviderLabel(provider: String): String =
        when (provider) {
            "xvideos" -> "xVideos"
            "xnxx" -> "XNXX"
            "btbf" -> "BornToBeFuck"
            "camcaps" -> "CamCaps"
            "xmovies" -> "XMoviesForYou"
            "sxyprn" -> "SxyPrn"
            "pornhoarder" -> "PornHoarder"
            "hornysimp" -> "HornySimp"
            "porntrex" -> "PornTrex"
            "porntrex4k" -> "PornTrex 4K"
            "hornyfap" -> "HornyFap"
            "thothd" -> "ThotHD"
            "erothots" -> "EroThots"
            "pimpbunny" -> "PimpBunny"
            else -> provider
        }
}
