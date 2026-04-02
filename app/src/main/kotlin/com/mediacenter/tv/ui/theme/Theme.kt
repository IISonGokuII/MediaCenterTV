package com.mediacenter.tv.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.tv.material3.*

// ── Farben ──────────────────────────────────────────────────────────────────
val PrimaryBlue   = Color(0xFF1E88E5)
val AccentOrange  = Color(0xFFFF6D00)
val SurfaceDark   = Color(0xFF121212)
val SurfaceCard   = Color(0xFF1E1E1E)
val SurfaceCardHover = Color(0xFF2A2A2A)
val TextPrimary   = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFB0BEC5)
val Focused       = Color(0xFF42A5F5)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    secondary = AccentOrange,
    onSecondary = Color.White,
    background = SurfaceDark,
    surface = SurfaceCard,
    onSurface = TextPrimary,
    onBackground = TextPrimary,
    error = Color(0xFFCF6679)
)

@Composable
fun MediaCenterTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography(),
        content = content
    )
}

// Alias damit wir nicht androidx.tv vs androidx.compose verwechseln
typealias McColors = ColorScheme
