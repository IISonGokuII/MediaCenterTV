package com.mediacenter.tv.ui.addons

import android.os.SystemClock
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.tv.material3.ClickableSurfaceDefaults
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Icon
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.mediacenter.tv.data.addon.model.AddonCategory
import com.mediacenter.tv.data.addon.model.AddonMediaItem
import com.mediacenter.tv.data.favorite.FavoritePerformer
import com.mediacenter.tv.data.search.SearchHistoryEntry
import com.mediacenter.tv.ui.home.MediaTile
import com.mediacenter.tv.ui.theme.PrimaryBlue
import com.mediacenter.tv.ui.theme.Focused
import com.mediacenter.tv.ui.theme.SurfaceCard
import com.mediacenter.tv.ui.theme.SurfaceCardHover
import com.mediacenter.tv.ui.theme.SurfaceDark
import com.mediacenter.tv.ui.theme.TextPrimary
import com.mediacenter.tv.ui.theme.TextSecondary
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private sealed interface CuminationBrowserRow {
    val key: String
}

private data class CuminationHeaderRow(
    override val key: String,
    val title: String
) : CuminationBrowserRow

private data class CuminationFavoriteRow(
    val favorite: FavoritePerformer
) : CuminationBrowserRow {
    override val key: String = "favorite_${favorite.performerKey}"
}

private data class CuminationSearchHistoryRow(
    val entry: SearchHistoryEntry
) : CuminationBrowserRow {
    override val key: String = "search_${entry.key}"
}

private data class CuminationCategoryRow(
    val category: AddonCategory
) : CuminationBrowserRow {
    override val key: String = "category_${category.id.ifBlank { category.title }}"
}

private data class CuminationItemRow(
    val item: AddonMediaItem
) : CuminationBrowserRow {
    override val key: String = "item_${item.id}"
}

private data class CuminationPreviewContent(
    val title: String,
    val description: String,
    val imageUrl: String,
    val badge: String
)

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun AddonBrowserScreen(
    onBack: () -> Unit,
    onPlayMedia: (url: String, title: String) -> Unit,
    viewModel: AddonBrowserViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showSearchDialog by remember { mutableStateOf(false) }
    var searchQuery by remember(state.currentProvider) { mutableStateOf("") }
    val handleBrowserItemClick: (AddonMediaItem) -> Unit = { item ->
        if (item.extras["action"] == "search_prompt") {
            showSearchDialog = true
        } else if (item.isPlayable) {
            viewModel.resolvePlayableItem(item, onPlayMedia)
        } else {
            viewModel.openFolder(item)
        }
    }

    BackHandler {
        if (!viewModel.onBackInsideAddon()) onBack()
    }

    Box(modifier = Modifier.fillMaxSize().background(SurfaceDark)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 48.dp, vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = {
                        if (!viewModel.onBackInsideAddon()) onBack()
                    },
                    colors = ClickableSurfaceDefaults.colors(
                        containerColor = Color.Transparent,
                        focusedContainerColor = SurfaceCard
                    )
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Zurueck",
                        tint = TextPrimary,
                        modifier = Modifier.size(36.dp).padding(6.dp)
                    )
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(state.addonTitle, color = TextSecondary, fontSize = 12.sp)
                    Text(state.headerTitle, color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
                if (state.addonId == "plugin.video.cumination" && state.currentProvider.isNotBlank()) {
                    Surface(
                        onClick = { showSearchDialog = true },
                        colors = ClickableSurfaceDefaults.colors(
                            containerColor = Color.Transparent,
                            focusedContainerColor = SurfaceCard
                        )
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Suchen",
                            tint = TextPrimary,
                            modifier = Modifier.size(36.dp).padding(6.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                }
                if (state.isResolving) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        androidx.compose.material3.CircularProgressIndicator(
                            color = PrimaryBlue,
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Loese Stream...", color = TextSecondary, fontSize = 12.sp)
                    }
                }
            }

            when {
                state.isLoading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        androidx.compose.material3.CircularProgressIndicator(color = PrimaryBlue)
                    }
                }

                state.categories.isEmpty() && state.items.isEmpty() && state.favoritePerformers.isEmpty() -> {
                    EmptyBrowserState()
                }

                state.addonId == "plugin.video.cumination" -> {
                    CuminationBrowserContent(
                        state = state,
                        onSearchHistoryClick = viewModel::reopenSearch,
                        onFavoriteClick = viewModel::openFavoritePerformer,
                        onCategoryClick = viewModel::openCategory,
                        onItemClick = handleBrowserItemClick,
                        onItemLongClick = viewModel::openPerformerContextMenu
                    )
                }

                else -> {
                    DefaultBrowserContent(
                        state = state,
                        onFavoriteClick = viewModel::openFavoritePerformer,
                        onCategoryClick = viewModel::openCategory,
                        onItemClick = handleBrowserItemClick,
                        onItemLongClick = viewModel::openPerformerContextMenu
                    )
                }
            }
        }

        if (showSearchDialog) {
            SearchOverlay(
                providerLabel = state.headerTitle,
                query = searchQuery,
                history = state.searchHistory,
                onQueryChange = { value -> searchQuery = value },
                onSubmit = {
                    viewModel.searchCurrentProvider(searchQuery)
                    showSearchDialog = false
                },
                onHistorySelected = { entry ->
                    searchQuery = entry.query
                    viewModel.reopenSearch(entry)
                    showSearchDialog = false
                },
                onDismiss = { showSearchDialog = false }
            )
        }

        state.error?.let { error ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Surface(
                    onClick = { viewModel.dismissError() },
                    colors = ClickableSurfaceDefaults.colors(containerColor = Color(0xFF8E2424))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.ErrorOutline,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(error, color = Color.White, fontSize = 13.sp)
                    }
                }
            }
        }

        state.performerContextMenu?.let { menu ->
            PerformerContextOverlay(
                menu = menu,
                onOpen = viewModel::openCurrentPerformer,
                onToggleFavorite = viewModel::toggleCurrentPerformerFavorite,
                onDismiss = viewModel::dismissPerformerContextMenu
            )
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun SearchOverlay(
    providerLabel: String,
    query: String,
    history: List<SearchHistoryEntry>,
    onQueryChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onHistorySelected: (SearchHistoryEntry) -> Unit,
    onDismiss: () -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    BackHandler(onBack = onDismiss)

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.72f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .width(760.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(SurfaceCard)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "$providerLabel durchsuchen",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SurfaceDark)
                    .border(2.dp, Focused, RoundedCornerShape(14.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                if (query.isBlank()) {
                    Text("Suchbegriff eingeben", color = TextSecondary, fontSize = 16.sp)
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )
            }
            if (history.isNotEmpty()) {
                Text("Zuletzt gesucht", color = TextSecondary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(history, key = { it.key }) { entry ->
                        Surface(
                            onClick = { onHistorySelected(entry) },
                            colors = ClickableSurfaceDefaults.colors(
                                containerColor = SurfaceDark,
                                focusedContainerColor = SurfaceCardHover
                            )
                        ) {
                            Text(
                                text = entry.query,
                                color = TextPrimary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TvActionButton(
                    title = "Suchen",
                    onClick = onSubmit,
                    modifier = Modifier.weight(1f)
                )
                TvActionButton(
                    title = "Schliessen",
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f),
                    primary = false
                )
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun PerformerContextOverlay(
    menu: PerformerContextMenuState,
    onOpen: () -> Unit,
    onToggleFavorite: () -> Unit,
    onDismiss: () -> Unit
) {
    val primaryFocusRequester = remember { FocusRequester() }
    val closeFocusRequester = remember { FocusRequester() }
    val interactionsUnlocked by produceState(initialValue = false, key1 = menu.openedAtMs) {
        val delayMs = (menu.openedAtMs + 700L - SystemClock.elapsedRealtime()).coerceAtLeast(0L)
        if (delayMs > 0L) {
            delay(delayMs)
        }
        value = true
    }
    BackHandler(onBack = onDismiss)

    LaunchedEffect(menu.performerName, menu.performerUrl, menu.isLoading) {
        if (menu.isLoading) return@LaunchedEffect
        if (menu.canOpen) {
            primaryFocusRequester.requestFocus()
        } else {
            closeFocusRequester.requestFocus()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.72f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .width(720.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(SurfaceCard)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = if (menu.performerName.isNotBlank()) menu.performerName else menu.itemTitle,
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            if (menu.itemTitle.isNotBlank() && menu.performerName.isNotBlank()) {
                Text(menu.itemTitle, color = TextSecondary, fontSize = 14.sp)
            }
            when {
                menu.isLoading -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        androidx.compose.material3.CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = PrimaryBlue
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("Darstellerin wird ermittelt...", color = TextSecondary, fontSize = 14.sp)
                    }
                }
                menu.errorMessage != null -> {
                    Text(menu.errorMessage, color = TextSecondary, fontSize = 14.sp)
                }
                else -> {
                    Text(
                        "Profil fuer ${menu.performerName.ifBlank { "dieses Video" }} direkt oeffnen oder als Favorit merken.",
                        color = TextSecondary,
                        fontSize = 14.sp
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                if (menu.canOpen && !menu.isLoading) {
                    TvActionButton(
                        title = menu.primaryActionLabel,
                        onClick = { if (interactionsUnlocked) onOpen() },
                        modifier = Modifier
                            .weight(1f)
                            .focusRequester(primaryFocusRequester)
                    )
                }
                if ((menu.performerName.isNotBlank() || menu.performerUrl.isNotBlank()) && !menu.isLoading) {
                    TvActionButton(
                        title = if (menu.isFavorite) "Aus Favoriten entfernen" else "Zu Favoriten",
                        onClick = { if (interactionsUnlocked) onToggleFavorite() },
                        modifier = Modifier.weight(1f),
                        primary = false
                    )
                }
            }
            TvActionButton(
                title = "Schliessen",
                onClick = { if (interactionsUnlocked) onDismiss() },
                modifier = Modifier.focusRequester(closeFocusRequester),
                primary = false
            )
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TvActionButton(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    primary: Boolean = true
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        colors = ClickableSurfaceDefaults.colors(
            containerColor = if (primary) PrimaryBlue else SurfaceDark,
            focusedContainerColor = if (primary) Focused else SurfaceCardHover
        )
    ) {
        Text(
            text = title,
            color = TextPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
    }
}

@Composable
private fun EmptyBrowserState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.Folder,
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(52.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text("Keine Inhalte gefunden", color = TextSecondary, fontSize = 16.sp)
        }
    }
}

@Composable
private fun DefaultBrowserContent(
    state: AddonBrowserUiState,
    onFavoriteClick: (FavoritePerformer) -> Unit,
    onCategoryClick: (AddonCategory) -> Unit,
    onItemClick: (AddonMediaItem) -> Unit,
    onItemLongClick: (AddonMediaItem) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        if (state.favoritePerformers.isNotEmpty()) {
            item {
                PerformerFavoritesRow(
                    favorites = state.favoritePerformers,
                    onFavoriteClick = onFavoriteClick
                )
            }
        }

        if (state.categories.isNotEmpty()) {
            item {
                CategorySection(
                    categories = state.categories,
                    onCategoryClick = onCategoryClick
                )
            }
        }

        if (state.items.isNotEmpty()) {
            item {
                SectionTitle("Inhalte")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 48.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.items, key = { it.id }) { item ->
                        AddonItemTile(
                            item = item,
                            onClick = { onItemClick(item) },
                            onLongClick = { onItemLongClick(item) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun CuminationBrowserContent(
    state: AddonBrowserUiState,
    onSearchHistoryClick: (SearchHistoryEntry) -> Unit,
    onFavoriteClick: (FavoritePerformer) -> Unit,
    onCategoryClick: (AddonCategory) -> Unit,
    onItemClick: (AddonMediaItem) -> Unit,
    onItemLongClick: (AddonMediaItem) -> Unit
) {
    val rows = remember(state.searchHistory, state.favoritePerformers, state.categories, state.items) {
        buildCuminationRows(state)
    }
    val firstSelectableKey = remember(rows) {
        rows.firstOrNull { row -> row.toPreviewContent() != null }?.key
    }
    var selectedKey by remember(state.headerTitle, state.currentProvider) {
        mutableStateOf(firstSelectableKey)
    }

    LaunchedEffect(rows) {
        if (rows.none { it.key == selectedKey && it.toPreviewContent() != null }) {
            selectedKey = rows.firstOrNull { it.toPreviewContent() != null }?.key
        }
    }

    val preview = rows.firstOrNull { it.key == selectedKey }?.toPreviewContent()
        ?: rows.firstOrNull { it.toPreviewContent() != null }?.toPreviewContent()

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 48.dp, end = 48.dp, bottom = 28.dp),
        horizontalArrangement = Arrangement.spacedBy(28.dp)
    ) {
        LazyColumn(
            modifier = Modifier
                .weight(0.44f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(end = 8.dp)
        ) {
            items(rows, key = { it.key }) { row ->
                when (row) {
                    is CuminationHeaderRow -> {
                        Text(
                            text = row.title,
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp, start = 4.dp)
                        )
                    }

                    is CuminationFavoriteRow -> {
                        CuminationListRow(
                            title = row.favorite.performerName,
                            subtitle = "Favoritin",
                            icon = Icons.Default.Person,
                            onFocus = { selectedKey = row.key },
                            onClick = { onFavoriteClick(row.favorite) }
                        )
                    }

                    is CuminationSearchHistoryRow -> {
                        CuminationListRow(
                            title = row.entry.query,
                            subtitle = historySubtitle(row.entry),
                            icon = Icons.Default.History,
                            onFocus = { selectedKey = row.key },
                            onClick = { onSearchHistoryClick(row.entry) }
                        )
                    }

                    is CuminationCategoryRow -> {
                        CuminationListRow(
                            title = row.category.title,
                            subtitle = "Kategorie",
                            icon = Icons.Default.Folder,
                            onFocus = { selectedKey = row.key },
                            onClick = { onCategoryClick(row.category) }
                        )
                    }

                    is CuminationItemRow -> {
                        CuminationListRow(
                            title = row.item.title,
                            subtitle = row.item.description.ifBlank {
                                if (row.item.isPlayable) "Video" else "Ordner"
                            },
                            icon = if (row.item.isPlayable) Icons.Default.PlayArrow else Icons.Default.Folder,
                            onFocus = { selectedKey = row.key },
                            onClick = { onItemClick(row.item) },
                            onLongClick = { onItemLongClick(row.item) }
                        )
                    }
                }
            }
        }

        CuminationPreviewPane(
            modifier = Modifier.weight(0.56f),
            preview = preview
        )
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun CuminationListRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onFocus: () -> Unit,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null
) {
    var suppressClickUntil by remember { mutableStateOf(0L) }
    val coroutineScope = rememberCoroutineScope()
    var longPressJob by remember { mutableStateOf<Job?>(null) }
    var longPressTriggered by remember { mutableStateOf(false) }

    Surface(
        onClick = {
            if (SystemClock.elapsedRealtime() < suppressClickUntil) return@Surface
            onClick()
        },
        modifier = Modifier
            .fillMaxWidth()
            .onFocusChanged { if (it.isFocused) onFocus() }
            .onPreviewKeyEvent { event ->
                if (onLongClick == null) {
                    return@onPreviewKeyEvent false
                }

                val isCenterKey =
                    event.key == Key.DirectionCenter || event.key == Key.Enter || event.key == Key.NumPadEnter

                if (event.type == KeyEventType.KeyDown && event.key == Key.Menu) {
                    suppressClickUntil = SystemClock.elapsedRealtime() + 900L
                    onLongClick()
                    true
                } else if (event.type == KeyEventType.KeyDown && isCenterKey) {
                    if (longPressJob == null) {
                        longPressTriggered = false
                        longPressJob = coroutineScope.launch {
                            delay(450L)
                            longPressTriggered = true
                            suppressClickUntil = SystemClock.elapsedRealtime() + 1200L
                            onLongClick()
                        }
                    }
                    false
                } else if (event.type == KeyEventType.KeyUp && isCenterKey) {
                    longPressJob?.cancel()
                    longPressJob = null
                    if (longPressTriggered) {
                        longPressTriggered = false
                        true
                    } else {
                        false
                    }
                } else {
                    false
                }
            },
        colors = ClickableSurfaceDefaults.colors(
            containerColor = SurfaceCard,
            focusedContainerColor = SurfaceCardHover
        ),
        scale = ClickableSurfaceDefaults.scale(focusedScale = 1.03f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = TextPrimary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (subtitle.isNotBlank()) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        color = TextSecondary,
                        fontSize = 12.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun CuminationPreviewPane(
    modifier: Modifier = Modifier,
    preview: CuminationPreviewContent?
) {
    val context = LocalContext.current
    val previewRequest = remember(preview?.imageUrl) {
        val imageUrl = preview?.imageUrl.orEmpty()
        if (imageUrl.isBlank()) null else ImageRequest.Builder(context)
            .data(imageUrl)
            .size(960, 540)
            .crossfade(false)
            .build()
    }
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(18.dp))
            .background(SurfaceCard)
            .padding(20.dp)
    ) {
        if (preview == null) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Folder,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(54.dp)
                )
                Spacer(Modifier.height(12.dp))
                Text("Waehle links einen Eintrag aus", color = TextSecondary, fontSize = 16.sp)
            }
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Black)
                ) {
                    if (previewRequest != null) {
                        AsyncImage(
                            model = previewRequest,
                            contentDescription = preview.title,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(6.dp)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Folder,
                            contentDescription = null,
                            tint = TextSecondary,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(54.dp)
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
                if (preview.badge.isNotBlank()) {
                    Text(
                        text = preview.badge,
                        color = PrimaryBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(8.dp))
                }
                Text(
                    text = preview.title,
                    color = TextPrimary,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (preview.description.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = preview.description,
                        color = TextSecondary,
                        fontSize = 12.sp,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

private fun buildCuminationRows(state: AddonBrowserUiState): List<CuminationBrowserRow> = buildList {
    if (state.searchHistory.isNotEmpty()) {
        add(CuminationHeaderRow("header_search_history", "Gesucht"))
        state.searchHistory.forEach { add(CuminationSearchHistoryRow(it)) }
    }
    if (state.favoritePerformers.isNotEmpty()) {
        add(CuminationHeaderRow("header_favorites", "Favoritinnen"))
        state.favoritePerformers.forEach { add(CuminationFavoriteRow(it)) }
    }
    if (state.categories.isNotEmpty()) {
        add(CuminationHeaderRow("header_categories", "Bereiche"))
        state.categories.forEach { add(CuminationCategoryRow(it)) }
    }
    if (state.items.isNotEmpty()) {
        add(CuminationHeaderRow("header_items", "Videos und Ordner"))
        state.items.forEach { add(CuminationItemRow(it)) }
    }
}

private fun CuminationBrowserRow.toPreviewContent(): CuminationPreviewContent? =
    when (this) {
        is CuminationHeaderRow -> null
        is CuminationFavoriteRow -> CuminationPreviewContent(
            title = favorite.performerName,
            description = "Favoritin fuer ${favorite.provider.ifBlank { "Cumination" }} direkt oeffnen.",
            imageUrl = favorite.thumbnailUrl,
            badge = "Favoritin"
        )
        is CuminationSearchHistoryRow -> CuminationPreviewContent(
            title = entry.query,
            description = "Diesen Suchbegriff in der aktuellen Quelle erneut oeffnen.",
            imageUrl = "",
            badge = "Gesucht"
        )
        is CuminationCategoryRow -> CuminationPreviewContent(
            title = category.title,
            description = "Kategorie direkt oeffnen.",
            imageUrl = category.thumbnailUrl,
            badge = "Kategorie"
        )
        is CuminationItemRow -> CuminationPreviewContent(
            title = item.title,
            description = item.description.ifBlank {
                if (item.isPlayable) {
                    "Video direkt starten. Langes Druecken oeffnet den Darstellerinnen-Kontext."
                } else {
                    "Ordner oeffnen."
                }
            },
            imageUrl = item.backdropUrl.ifBlank { item.thumbnailUrl },
            badge = if (item.isPlayable) "Video" else "Ordner"
        )
    }

private fun historySubtitle(entry: SearchHistoryEntry): String =
    when (entry.provider) {
        "xvideos" -> "Gesucht in xVideos"
        "xnxx" -> "Gesucht in XNXX"
        "btbf" -> "Gesucht in BornToBeFuck"
        "camcaps" -> "Gesucht in CamCaps"
        "xmovies" -> "Gesucht in XMoviesForYou"
        "sxyprn" -> "Gesucht in SxyPrn"
        "pornhoarder" -> "Gesucht in PornHoarder"
        "hornysimp" -> "Gesucht in HornySimp"
        "porntrex" -> "Gesucht in PornTrex"
        "porntrex4k" -> "Gesucht in PornTrex 4K"
        "hornyfap" -> "Gesucht in HornyFap"
        "thothd" -> "Gesucht in ThotHD"
        "erothots" -> "Gesucht in EroThots"
        "pimpbunny" -> "Gesucht in PimpBunny"
        else -> "Zuletzt gesucht"
    }

@Composable
private fun PerformerFavoritesRow(
    favorites: List<FavoritePerformer>,
    onFavoriteClick: (FavoritePerformer) -> Unit
) {
    SectionTitle("Favorisierte Darstellerinnen")
    LazyRow(
        contentPadding = PaddingValues(horizontal = 48.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(favorites, key = { it.performerKey }) { favorite ->
            MediaTile(
                title = favorite.performerName,
                thumbnailUrl = favorite.thumbnailUrl,
                onFocus = {},
                onClick = { onFavoriteClick(favorite) }
            )
        }
    }
}

@Composable
private fun CategorySection(
    categories: List<AddonCategory>,
    onCategoryClick: (AddonCategory) -> Unit
) {
    SectionTitle("Kategorien")
    LazyRow(
        contentPadding = PaddingValues(horizontal = 48.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories, key = { it.id.ifBlank { it.title } }) { category ->
            MediaTile(
                title = category.title,
                thumbnailUrl = category.thumbnailUrl,
                onFocus = {},
                onClick = { onCategoryClick(category) }
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        color = TextPrimary,
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 48.dp, bottom = 12.dp)
    )
}

@Composable
private fun AddonItemTile(
    item: AddonMediaItem,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    MediaTile(
        title = item.title,
        thumbnailUrl = item.thumbnailUrl,
        onFocus = {},
        onClick = onClick,
        onLongClick = onLongClick
    )
}
