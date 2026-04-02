package com.mediacenter.tv.ui.home

import android.os.SystemClock
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.tv.material3.*
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.mediacenter.tv.domain.model.Category
import com.mediacenter.tv.domain.model.MediaItem
import com.mediacenter.tv.ui.theme.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun HomeScreen(
    onPlayMedia: (url: String, title: String) -> Unit,
    onOpenAddons: () -> Unit,
    onOpenDownloads: () -> Unit,
    onOpenSettings: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var selectedItem by remember { mutableStateOf<MediaItem?>(null) }
    val context = LocalContext.current
    val backdropRequest = remember(context, selectedItem?.backdropUrl, state.featuredItem?.backdropUrl) {
        val url = selectedItem?.backdropUrl ?: state.featuredItem?.backdropUrl ?: ""
        if (url.isBlank()) null else ImageRequest.Builder(context)
            .data(url)
            .size(1280, 720)
            .crossfade(false)
            .build()
    }

    Box(modifier = Modifier.fillMaxSize().background(SurfaceDark)) {

        // ── Hintergrund-Backdrop ──────────────────────────────────────────────
        AnimatedContent(targetState = backdropRequest, transitionSpec = { fadeIn() togetherWith fadeOut() }) { request ->
            if (request != null) {
                AsyncImage(
                    model = request,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
        // Gradient über dem Backdrop
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    colors = listOf(Color.Transparent, SurfaceDark.copy(alpha = 0.7f), SurfaceDark),
                    startY = 0f, endY = 1200f
                )
            )
        )

        Column(modifier = Modifier.fillMaxSize()) {

            // ── Top-Bar ───────────────────────────────────────────────────────
            TopBar(
                onOpenAddons = onOpenAddons,
                onOpenDownloads = onOpenDownloads,
                onOpenSettings = onOpenSettings
            )

            // ── Featured Hero ─────────────────────────────────────────────────
            val hero = selectedItem ?: state.featuredItem
            if (hero != null) {
                HeroSection(
                    item = hero,
                    onPlay = { onPlayMedia(hero.streamUrl, hero.title) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Kategorien-Reihen ─────────────────────────────────────────────
            if (state.isLoading) {
                Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = PrimaryBlue)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    contentPadding = PaddingValues(bottom = 32.dp)
                ) {
                    // Zuletzt gesehen
                    if (state.recentlyWatched.isNotEmpty()) {
                        item {
                            SectionTitle("Zuletzt gesehen")
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 48.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(state.recentlyWatched) { entry ->
                                    MediaTile(
                                        title = entry.title,
                                        thumbnailUrl = entry.thumbnailUrl,
                                        progress = entry.progress,
                                        onFocus = {},
                                        onClick = {
                                            if (entry.streamUrl.isNotBlank()) {
                                                onPlayMedia(entry.streamUrl, entry.title)
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Addon-Kategorien
                    items(state.categories) { category ->
                        CategoryRow(
                            category = category,
                            onItemFocused = { selectedItem = it },
                            onItemClicked = { onPlayMedia(it.streamUrl, it.title) }
                        )
                    }
                }
            }
        }
    }
}

// ── Top-Bar ──────────────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun TopBar(
    onOpenAddons: () -> Unit,
    onOpenDownloads: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 48.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "MediaCenter",
            color = TextPrimary,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NavButton(icon = Icons.Default.Extension, label = "Addons", onClick = onOpenAddons)
            NavButton(icon = Icons.Default.Download, label = "Downloads", onClick = onOpenDownloads)
            NavButton(icon = Icons.Default.Settings, label = "Einstellungen", onClick = onOpenSettings)
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun NavButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier,
        colors = ClickableSurfaceDefaults.colors(
            containerColor = SurfaceCard,
            focusedContainerColor = PrimaryBlue
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(imageVector = icon, contentDescription = label, tint = TextPrimary, modifier = Modifier.size(18.dp))
            Text(text = label, color = TextPrimary, fontSize = 13.sp)
        }
    }
}

// ── Hero-Bereich ──────────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun HeroSection(item: MediaItem, onPlay: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 48.dp)
    ) {
        Text(
            text = item.title,
            color = TextPrimary,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        if (item.description.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = item.description,
                color = TextSecondary,
                fontSize = 14.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.widthIn(max = 600.dp)
            )
        }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(
                onClick = onPlay,
                colors = ClickableSurfaceDefaults.colors(
                    containerColor = PrimaryBlue,
                    focusedContainerColor = Focused
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Abspielen", tint = Color.White)
                    Text("Abspielen", color = Color.White, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

// ── Kategorie-Reihe ──────────────────────────────────────────────────────────

@Composable
private fun CategoryRow(
    category: Category,
    onItemFocused: (MediaItem) -> Unit,
    onItemClicked: (MediaItem) -> Unit
) {
    Column {
        SectionTitle(category.title)
        LazyRow(
            contentPadding = PaddingValues(horizontal = 48.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(category.items, key = { it.id }) { item ->
                MediaTile(
                    title = item.title,
                    thumbnailUrl = item.thumbnailUrl,
                    progress = 0f,
                    onFocus = { onItemFocused(item) },
                    onClick = { onItemClicked(item) }
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        color = TextPrimary,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 48.dp, bottom = 12.dp)
    )
}

// ── Media-Kachel ─────────────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MediaTile(
    title: String,
    thumbnailUrl: String,
    progress: Float = 0f,
    onFocus: () -> Unit,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val TILE_W = 200.dp
    val TILE_H = 120.dp
    val context = LocalContext.current
    val thumbnailRequest = remember(context, thumbnailUrl) {
        if (thumbnailUrl.isBlank()) null else ImageRequest.Builder(context)
            .data(thumbnailUrl)
            .size(400, 240)
            .crossfade(false)
            .build()
    }
    var suppressClickUntil by remember { mutableStateOf(0L) }
    val coroutineScope = rememberCoroutineScope()
    var longPressJob by remember { mutableStateOf<Job?>(null) }
    var longPressTriggered by remember { mutableStateOf(false) }

    Surface(
        onClick = {
            if (SystemClock.elapsedRealtime() < suppressClickUntil) return@Surface
            onClick()
        },
        modifier = modifier
            .width(TILE_W)
            .onFocusChanged(onFocus)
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
        border = ClickableSurfaceDefaults.border(
            focusedBorder = Border(BorderStroke(2.dp, Focused), shape = RoundedCornerShape(8.dp))
        ),
        scale = ClickableSurfaceDefaults.scale(focusedScale = 1.05f)
    ) {
        Column {
            Box(modifier = Modifier.width(TILE_W).height(TILE_H)) {
                if (thumbnailRequest != null) {
                    AsyncImage(
                        model = thumbnailRequest,
                        contentDescription = title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(SurfaceCardHover, SurfaceCard)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Image,
                            contentDescription = null,
                            tint = TextSecondary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                // Fortschritts-Balken
                if (progress > 0f) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .height(3.dp)
                            .background(Color.Gray.copy(alpha = 0.5f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress)
                                .fillMaxHeight()
                                .background(PrimaryBlue)
                        )
                    }
                }
            }
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 12.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

// Extension: onFocusChanged für Surface
@Composable
private fun Modifier.onFocusChanged(onFocus: () -> Unit): Modifier =
    this.onFocusChanged { if (it.isFocused) onFocus() }
