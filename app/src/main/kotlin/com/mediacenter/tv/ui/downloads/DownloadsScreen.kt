package com.mediacenter.tv.ui.downloads

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.LinearProgressIndicator
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.tv.material3.*
import coil.compose.AsyncImage
import com.mediacenter.tv.data.download.DownloadItem
import com.mediacenter.tv.data.download.DownloadStatus
import com.mediacenter.tv.ui.theme.*
import java.io.File

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun DownloadsScreen(
    onBack: () -> Unit,
    onPlay: (url: String, title: String) -> Unit,
    viewModel: DownloadsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(SurfaceDark)) {
        Column(modifier = Modifier.fillMaxSize()) {

            // ── Header ────────────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 48.dp, vertical = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = onBack,
                    colors = ClickableSurfaceDefaults.colors(containerColor = Color.Transparent, focusedContainerColor = SurfaceCard)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück", tint = TextPrimary, modifier = Modifier.size(36.dp).padding(6.dp))
                }
                Spacer(Modifier.width(16.dp))
                Text("Downloads", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                // Zusammenfassung
                val completed = state.downloads.count { it.status == DownloadStatus.COMPLETED }
                val active = state.downloads.count { it.status == DownloadStatus.DOWNLOADING }
                Text("$completed fertig  ·  $active aktiv", color = TextSecondary, fontSize = 13.sp)
            }

            if (state.downloads.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Download, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(64.dp))
                        Spacer(Modifier.height(16.dp))
                        Text("Noch keine Downloads", color = TextSecondary, fontSize = 16.sp)
                        Text("Starte einen Download aus dem Addon-Browser", color = TextSecondary.copy(alpha = 0.6f), fontSize = 13.sp)
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 48.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.downloads, key = { it.id }) { item ->
                        DownloadCard(
                            item = item,
                            onPlay = {
                                if (item.localPath.isNotEmpty() && File(item.localPath).exists()) {
                                    onPlay("file://${item.localPath}", item.title)
                                }
                            },
                            onCancel = { viewModel.cancel(item.id) },
                            onDelete = { viewModel.delete(item.id) }
                        )
                    }
                }
            }
        }

        // Statusmeldung
        state.message?.let { msg ->
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.BottomCenter) {
                Surface(
                    onClick = { viewModel.dismissMessage() },
                    colors = ClickableSurfaceDefaults.colors(containerColor = SurfaceCard)
                ) {
                    Text(msg, color = TextPrimary, modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun DownloadCard(
    item: DownloadItem,
    onPlay: () -> Unit,
    onCancel: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        onClick = {},
        colors = ClickableSurfaceDefaults.colors(containerColor = SurfaceCard, focusedContainerColor = SurfaceCardHover),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            // Thumbnail
            Box(modifier = Modifier.size(width = 100.dp, height = 60.dp)) {
                if (item.thumbnailUrl.isNotEmpty()) {
                    AsyncImage(model = item.thumbnailUrl, contentDescription = item.title, modifier = Modifier.fillMaxSize())
                } else {
                    Box(modifier = Modifier.fillMaxSize().background(SurfaceDark), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.VideoFile, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(28.dp))
                    }
                }
                // Status-Overlay
                val statusColor = when (item.status) {
                    DownloadStatus.COMPLETED -> Color(0xFF388E3C)
                    DownloadStatus.FAILED -> Color.Red
                    DownloadStatus.DOWNLOADING -> PrimaryBlue
                    DownloadStatus.PAUSED -> AccentOrange
                    DownloadStatus.QUEUED -> TextSecondary
                }
                Box(
                    modifier = Modifier.align(Alignment.TopStart)
                        .background(statusColor.copy(alpha = 0.85f))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text(item.status.name, color = Color.White, fontSize = 8.sp)
                }
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(item.title, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(6.dp))

                // Fortschritts-Balken
                if (item.status == DownloadStatus.DOWNLOADING || item.status == DownloadStatus.PAUSED) {
                    LinearProgressIndicator(
                        progress = { item.progress },
                        modifier = Modifier.fillMaxWidth().height(4.dp),
                        color = PrimaryBlue,
                        trackColor = TextSecondary.copy(alpha = 0.3f)
                    )
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(formatBytes(item.downloadedBytes), color = TextSecondary, fontSize = 11.sp)
                        Text(formatBytes(item.totalBytes), color = TextSecondary, fontSize = 11.sp)
                    }
                } else if (item.status == DownloadStatus.COMPLETED) {
                    Text("${formatBytes(item.totalBytes)} · Fertig", color = Color(0xFF4CAF50), fontSize = 12.sp)
                } else if (item.status == DownloadStatus.FAILED) {
                    Text(item.errorMessage.ifEmpty { "Fehler" }, color = Color.Red, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }

            Spacer(Modifier.width(12.dp))

            // Aktionen
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (item.status == DownloadStatus.COMPLETED) {
                    ActionIconButton(icon = Icons.Default.PlayArrow, desc = "Abspielen", color = PrimaryBlue, onClick = onPlay)
                }
                if (item.status == DownloadStatus.DOWNLOADING || item.status == DownloadStatus.QUEUED) {
                    ActionIconButton(icon = Icons.Default.Stop, desc = "Abbrechen", color = AccentOrange, onClick = onCancel)
                }
                ActionIconButton(icon = Icons.Default.Delete, desc = "Löschen", color = Color.Red, onClick = onDelete)
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun ActionIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    desc: String,
    color: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        colors = ClickableSurfaceDefaults.colors(containerColor = color.copy(alpha = 0.15f), focusedContainerColor = color)
    ) {
        Icon(icon, contentDescription = desc, tint = color, modifier = Modifier.padding(8.dp).size(18.dp))
    }
}

private fun formatBytes(bytes: Long): String {
    return when {
        bytes < 1024 -> "$bytes B"
        bytes < 1024 * 1024 -> "${bytes / 1024} KB"
        bytes < 1024 * 1024 * 1024 -> "${"%.1f".format(bytes.toFloat() / 1024 / 1024)} MB"
        else -> "${"%.2f".format(bytes.toFloat() / 1024 / 1024 / 1024)} GB"
    }
}
