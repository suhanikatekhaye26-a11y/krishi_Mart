package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = ForestGreenPrimary,
    onPrimary = Color.White,
    primaryContainer = PaleGreenContainer,
    onPrimaryContainer = ForestGreenDark,
    secondary = OliveDrab,
    onSecondary = Color.White,
    secondaryContainer = PaleGreenSurface,
    onSecondaryContainer = ForestGreenDark,
    tertiary = HarvestGold,
    onTertiary = Color.White,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = Color(0xFF5D2100),
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = SurfaceCard,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceContainerHigh,
    onSurfaceVariant = TextSecondary,
    outline = OutlineBorder,
    outlineVariant = TrackBackground,
    error = ErrorRed,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = SageGreen,
    onPrimary = ForestGreenPrimary,
    primaryContainer = Color(0xFF0F3813),
    onPrimaryContainer = PaleGreenContainer,
    secondary = Color(0xFFAED581),
    onSecondary = Color(0xFF1B2E0A),
    tertiary = AmberWarm,
    onTertiary = Color(0xFF4A1A00),
    background = Color(0xFF111411),
    onBackground = Color(0xFFE1E4DD),
    surface = Color(0xFF191D19),
    onSurface = Color(0xFFE1E4DD),
    surfaceVariant = Color(0xFF262D24),
    onSurfaceVariant = Color(0xFFC3C8BB),
    outline = Color(0xFF8D9387)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

