package com.mediacenter.tv.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mediacenter.tv.data.addon.AddonManager
import com.mediacenter.tv.data.addon.model.Addon
import com.mediacenter.tv.data.addon.model.AddonStatus
import com.mediacenter.tv.data.media.WatchHistoryEntry
import com.mediacenter.tv.data.db.dao.WatchHistoryDao
import com.mediacenter.tv.domain.model.Category
import com.mediacenter.tv.domain.model.MediaItem
import com.mediacenter.tv.domain.model.MediaType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = false,
    val featuredItem: MediaItem? = null,
    val categories: List<Category> = emptyList(),
    val recentlyWatched: List<WatchHistoryEntry> = emptyList(),
    val installedAddons: List<Addon> = emptyList(),
    val error: String? = null
)

/**
 * Startseiten-Content. Prefetch fuer Addon-Kategorien ist absichtlich gedrosselt (Semaphore),
 * damit CPU/RAM/Netz auf TV-Geraeten niedrig bleiben — im Gegensatz zu Kodi ohne Python-Runtime
 * und ohne viele parallele Hintergrund-Dienste.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val addonManager: AddonManager,
    private val watchHistoryDao: WatchHistoryDao
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    init {
        observeAddons()
        observeHistory()
        loadContent()
    }

    private fun observeAddons() {
        viewModelScope.launch {
            addonManager.installedAddons.collect { addons ->
                _state.update { it.copy(installedAddons = addons) }
                // Kategorien für alle aktiven Addons laden
                loadAddonCategories(addons.filter { a -> a.status == AddonStatus.INSTALLED })
            }
        }
    }

    private fun observeHistory() {
        viewModelScope.launch {
            watchHistoryDao.observeRecent().collect { history ->
                _state.update { it.copy(recentlyWatched = history) }
            }
        }
    }

    private fun loadContent() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            // Demo-Kategorien (werden durch echte Addon-Daten ersetzt)
            val demoCategories = buildDemoCategories()
            _state.update {
                it.copy(
                    isLoading = false,
                    categories = demoCategories,
                    featuredItem = demoCategories.firstOrNull()?.items?.firstOrNull()
                )
            }
        }
    }

    private suspend fun loadAddonCategories(addons: List<Addon>) {
        val perAddonLimit = Semaphore(HOME_ADDON_PREFETCH_CONCURRENCY)
        val addonCategories = coroutineScope {
            addons.map { addon ->
                async {
                    perAddonLimit.withPermit { loadSingleAddonCategories(addon) }
                }
            }.awaitAll().flatten()
        }
        _state.update { state ->
            val updated = state.categories.filter { it.addonId.isEmpty() } + addonCategories
            state.copy(categories = updated)
        }
    }

    private suspend fun loadSingleAddonCategories(addon: Addon): List<Category> {
        val result = addonManager.executeAddon(addon.id, "getCategories").getOrNull()
            ?: return emptyList()

        // Kategorien mit begrenzter Parallelitaet (weniger gleichzeitige HTTP/JS-Last als Kodi mit voller Python-Runtime)
        val categoryLimit = Semaphore(HOME_CATEGORY_PREFETCH_CONCURRENCY)
        val categoriesFromAddon = coroutineScope {
            result.categories.map { addonCategory ->
                async {
                    categoryLimit.withPermit {
                        val itemArgs = buildMap {
                            if (addonCategory.id.isNotEmpty()) put("id", addonCategory.id)
                            if (addonCategory.url.isNotEmpty()) put("url", addonCategory.url)
                            if (addonCategory.title.isNotEmpty()) put("title", addonCategory.title)
                        }
                        val itemsResult = addonManager.executeAddon(addon.id, "getItems", itemArgs).getOrNull()
                            ?: return@withPermit null
                        val items = itemsResult.items.toMediaItems(addon)
                        if (items.isEmpty()) {
                            null
                        } else {
                            Category(
                                id = "addon_${addon.id}_${addonCategory.id.ifEmpty { addonCategory.title }}",
                                title = addonCategory.title.ifEmpty { addon.name },
                                items = items.take(MAX_ITEMS_PER_CATEGORY),
                                addonId = addon.id
                            )
                        }
                    }
                }
            }.awaitAll().filterNotNull()
        }

        if (categoriesFromAddon.isNotEmpty()) {
            return categoriesFromAddon
        }

        val directItems = result.items.toMediaItems(addon)
        return if (directItems.isNotEmpty()) {
            listOf(
                Category(
                    id = "addon_${addon.id}",
                    title = addon.name,
                    items = directItems.take(MAX_ITEMS_PER_CATEGORY),
                    addonId = addon.id
                )
            )
        } else {
            emptyList()
        }
    }

    fun refresh() = loadContent()

    companion object {
        /** Thumbnails pro Home-Zeile — kleiner als volle Addon-Ansicht, spart RAM und Coil-Decode. */
        private const val MAX_ITEMS_PER_CATEGORY = 16

        /** Max. parallele Addons beim Home-Prefetch (getCategories/getItems). */
        private const val HOME_ADDON_PREFETCH_CONCURRENCY = 2

        /** Max. parallele getItems-Aufrufe pro Addon auf der Startseite (viele Quellen = viele Requests). */
        private const val HOME_CATEGORY_PREFETCH_CONCURRENCY = 2
    }

    // ── Demo-Content bis Addons installiert sind ─────────────────────────────
    private fun buildDemoCategories(): List<Category> {
        val demoItems = (1..12).map { i ->
            MediaItem(
                id = "demo_$i",
                title = "Video $i",
                description = "Beispiel-Content $i — installiere Addons für echte Inhalte.",
                thumbnailUrl = "https://picsum.photos/seed/$i/320/180",
                backdropUrl = "https://picsum.photos/seed/${i}b/1280/720",
                streamUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                type = if (i % 3 == 0) MediaType.MOVIE else MediaType.EPISODE,
                year = 2020 + (i % 5),
                rating = 6f + (i % 4) * 0.5f
            )
        }
        return listOf(
            Category("trending", "Aktuell beliebt", demoItems.take(6)),
            Category("new", "Neu hinzugefügt", demoItems.reversed().take(6))
        )
    }

    private fun List<com.mediacenter.tv.data.addon.model.AddonMediaItem>.toMediaItems(addon: Addon): List<MediaItem> =
        map { item ->
            val thumbnailUrl = item.thumbnailUrl.toSafeText()
            val backdropUrl = item.backdropUrl.toSafeText(ifBlank = thumbnailUrl)
            MediaItem(
                id = item.id.toSafeText(),
                title = item.title.toSafeText(),
                description = item.description.toSafeText(),
                thumbnailUrl = thumbnailUrl,
                backdropUrl = backdropUrl,
                streamUrl = item.streamUrl.toSafeText(),
                type = when (item.type) {
                    "movie" -> MediaType.MOVIE
                    "episode" -> MediaType.EPISODE
                    "series" -> MediaType.SERIES
                    "live" -> MediaType.LIVE
                    "music" -> MediaType.MUSIC
                    else -> MediaType.UNKNOWN
                },
                duration = item.duration,
                year = item.year,
                rating = item.rating,
                addonId = addon.id,
                addonLabel = addon.name,
                isAdult = addon.isAdult,
                extras = item.extras
            )
        }

    private fun Any?.toSafeText(ifBlank: String = ""): String {
        val value = this?.toString().orEmpty()
        return if (value.isBlank()) ifBlank else value
    }
}
