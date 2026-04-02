package com.mediacenter.tv.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.tv.material3.*
import com.mediacenter.tv.ui.theme.*

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(SurfaceDark)) {
        Column(modifier = Modifier.fillMaxSize()) {

            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 48.dp, vertical = 24.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(onClick = onBack, colors = ClickableSurfaceDefaults.colors(containerColor = Color.Transparent, focusedContainerColor = SurfaceCard)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück", tint = TextPrimary, modifier = Modifier.size(36.dp).padding(6.dp))
                }
                Spacer(Modifier.width(16.dp))
                Text("Einstellungen", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 48.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                item { SettingSection("Wiedergabe") }
                item {
                    ToggleSetting(
                        icon = Icons.Default.HighQuality,
                        title = "HD-Qualität bevorzugen",
                        subtitle = "Höhere Auflösung wenn verfügbar",
                        checked = state.hdQuality,
                        onToggle = { viewModel.setHdQuality(it) }
                    )
                }
                item {
                    ToggleSetting(
                        icon = Icons.Default.PlayArrow,
                        title = "Autoplay",
                        subtitle = "Nächste Episode automatisch starten",
                        checked = state.autoplay,
                        onToggle = { viewModel.setAutoplay(it) }
                    )
                }

                item { Spacer(Modifier.height(8.dp)); SettingSection("Inhalte") }
                item {
                    ToggleSetting(
                        icon = Icons.Default.NoAdultContent,
                        title = "Inhalte für Erwachsene (18+)",
                        subtitle = "Addons mit Adult-Content anzeigen",
                        checked = state.adultContentEnabled,
                        onToggle = { viewModel.setAdultContent(it) }
                    )
                }

                item { Spacer(Modifier.height(8.dp)); SettingSection("Speicher") }
                item {
                    SelectSetting(
                        icon = Icons.Default.Storage,
                        title = "Cache-Größe",
                        options = listOf("512 MB", "1 GB", "2 GB"),
                        selected = state.cacheSizeIndex,
                        onSelect = { viewModel.setCacheSizeIndex(it) }
                    )
                }

                item { Spacer(Modifier.height(8.dp)); SettingSection("App-Info") }
                item {
                    InfoRow(icon = Icons.Default.Info, title = "Version", value = "1.0.20")
                }
                item {
                    InfoRow(icon = Icons.Default.Code, title = "Engine", value = "Kotlin · Media3 · Compose TV")
                }
            }
        }
    }
}

@Composable
private fun SettingSection(title: String) {
    Text(title, color = PrimaryBlue, fontSize = 12.sp, fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp))
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun ToggleSetting(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Surface(
        onClick = { onToggle(!checked) },
        colors = ClickableSurfaceDefaults.colors(containerColor = SurfaceCard, focusedContainerColor = SurfaceCardHover),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = TextPrimary, fontSize = 14.sp)
                Text(subtitle, color = TextSecondary, fontSize = 11.sp)
            }
            Switch(
                checked = checked,
                onCheckedChange = onToggle,
                colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = PrimaryBlue)
            )
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun SelectSetting(
    icon: ImageVector,
    title: String,
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit
) {
    Surface(
        onClick = { onSelect((selected + 1) % options.size) },
        colors = ClickableSurfaceDefaults.colors(containerColor = SurfaceCard, focusedContainerColor = SurfaceCardHover),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(16.dp))
            Text(title, color = TextPrimary, fontSize = 14.sp, modifier = Modifier.weight(1f))
            Text(options[selected], color = PrimaryBlue, fontSize = 13.sp)
        }
    }
}

@Composable
private fun InfoRow(icon: ImageVector, title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(16.dp))
        Text(title, color = TextSecondary, fontSize = 13.sp, modifier = Modifier.weight(1f))
        Text(value, color = TextPrimary, fontSize = 13.sp)
    }
}
