package com.mediacenter.tv.ui.player

import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.*
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.media3.ui.PlayerView
import androidx.tv.material3.*
import com.mediacenter.tv.ui.theme.*

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun PlayerScreen(
    streamUrl: String,
    title: String,
    onBack: () -> Unit,
    viewModel: PlayerViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    val focusRequester = remember { FocusRequester() }

    // Stream laden
    LaunchedEffect(streamUrl) {
        if (streamUrl.isNotEmpty()) {
            viewModel.load(url = streamUrl, title = title)
        }
        focusRequester.requestFocus()
    }

    // Beim Verlassen Fortschritt speichern
    DisposableEffect(Unit) {
        onDispose { viewModel.stopCurrentPlayback(saveProgress = true) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { event ->
                when {
                    event.type == KeyEventType.KeyDown && event.key == Key.Back -> {
                        onBack(); true
                    }
                    event.type == KeyEventType.KeyDown &&
                        (event.key == Key.DirectionCenter || event.key == Key.Enter || event.key == Key.NumPadEnter) -> {
                        viewModel.toggleControls(); true
                    }
                    event.type == KeyEventType.KeyDown && event.key == Key.DirectionRight -> {
                        viewModel.seekForward(); true
                    }
                    event.type == KeyEventType.KeyDown && event.key == Key.DirectionLeft -> {
                        viewModel.seekBackward(); true
                    }
                    event.type == KeyEventType.KeyDown &&
                        (event.key == Key.DirectionUp || event.key == Key.DirectionDown) -> {
                        viewModel.showControlsTemporarily(); true
                    }
                    event.type == KeyEventType.KeyDown && event.key == Key.MediaPlay -> {
                        viewModel.togglePlayPause(); true
                    }
                    event.type == KeyEventType.KeyDown && event.key == Key.MediaPause -> {
                        viewModel.togglePlayPause(); true
                    }
                    else -> false
                }
            }
    ) {
        // ── ExoPlayer Surface ─────────────────────────────────────────────────
        AndroidView(
            factory = {
                PlayerView(context).apply {
                    useController = false          // eigene Controls
                    layoutParams = FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                }
            },
            update = { view -> view.player = viewModel.player },
            modifier = Modifier.fillMaxSize()
        )

        // ── Buffering-Indikator ────────────────────────────────────────────────
        if (state.isBuffering) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = PrimaryBlue
            )
        }

        // ── Error-Anzeige ─────────────────────────────────────────────────────
        state.error?.let { err ->
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .background(Color.Black.copy(alpha = 0.7f), shape = MaterialTheme.shapes.medium)
                    .padding(24.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.ErrorOutline, contentDescription = null, tint = Color.Red, modifier = Modifier.size(48.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("Wiedergabefehler", color = Color.White, fontWeight = FontWeight.Bold)
                    Text(err, color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
                }
            }
        }

        // ── Player-Steuerung ──────────────────────────────────────────────────
        AnimatedVisibility(
            visible = state.showControls,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            PlayerControls(
                state = state,
                onBack = onBack,
                onPlayPause = { viewModel.togglePlayPause() },
                onSeekForward = { viewModel.seekForward() },
                onSeekBackward = { viewModel.seekBackward() },
                onSeekTo = { viewModel.seekTo(it) },
                onSpeedChange = { viewModel.setSpeed(it) }
            )
        }
    }
}

// ── Player-Steuerleiste ───────────────────────────────────────────────────────

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun PlayerControls(
    state: PlayerUiState,
    onBack: () -> Unit,
    onPlayPause: () -> Unit,
    onSeekForward: () -> Unit,
    onSeekBackward: () -> Unit,
    onSeekTo: (Long) -> Unit,
    onSpeedChange: (Float) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                androidx.compose.ui.graphics.Brush.verticalGradient(
                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f))
                )
            )
            .padding(horizontal = 48.dp, vertical = 24.dp)
    ) {
        Column {
            // Titel
            Text(
                text = state.title,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Seekbar
            val progress = if (state.durationMs > 0) state.positionMs.toFloat() / state.durationMs else 0f
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(4.dp),
                color = PrimaryBlue,
                trackColor = Color.White.copy(alpha = 0.3f)
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(formatTime(state.positionMs), color = Color.White, fontSize = 12.sp)
                Text(formatTime(state.durationMs), color = Color.Gray, fontSize = 12.sp)
            }

            Spacer(Modifier.height(8.dp))

            // Schaltflächen
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ControlButton(icon = Icons.AutoMirrored.Filled.ArrowBack, desc = "Zurück", onClick = onBack)
                Spacer(Modifier.width(16.dp))
                ControlButton(icon = Icons.Default.Replay10, desc = "-10s", onClick = onSeekBackward)
                Spacer(Modifier.width(16.dp))
                // Play/Pause — größer
                Surface(
                    onClick = onPlayPause,
                    colors = ClickableSurfaceDefaults.colors(
                        containerColor = PrimaryBlue,
                        focusedContainerColor = Focused
                    ),
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Icon(
                            imageVector = if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Play/Pause",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                Spacer(Modifier.width(16.dp))
                ControlButton(icon = Icons.Default.Forward10, desc = "+10s", onClick = onSeekForward)
                Spacer(Modifier.width(16.dp))
                // Wiedergabegeschwindigkeit
                SpeedButton(currentSpeed = state.playbackSpeed, onSpeedChange = onSpeedChange)
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun ControlButton(icon: ImageVector, desc: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        colors = ClickableSurfaceDefaults.colors(
            containerColor = Color.White.copy(alpha = 0.15f),
            focusedContainerColor = PrimaryBlue
        ),
        modifier = Modifier.size(44.dp)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Icon(imageVector = icon, contentDescription = desc, tint = Color.White, modifier = Modifier.size(22.dp))
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun SpeedButton(currentSpeed: Float, onSpeedChange: (Float) -> Unit) {
    val speeds = listOf(0.5f, 0.75f, 1f, 1.25f, 1.5f, 2f)
    val nextSpeed = speeds[(speeds.indexOf(currentSpeed) + 1) % speeds.size]
    Surface(
        onClick = { onSpeedChange(nextSpeed) },
        colors = ClickableSurfaceDefaults.colors(
            containerColor = Color.White.copy(alpha = 0.15f),
            focusedContainerColor = PrimaryBlue
        )
    ) {
        Text(
            text = "${currentSpeed}x",
            color = Color.White,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
        )
    }
}

private fun formatTime(ms: Long): String {
    val totalSec = ms / 1000
    val h = totalSec / 3600
    val m = (totalSec % 3600) / 60
    val s = totalSec % 60
    return if (h > 0) "%d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
}
