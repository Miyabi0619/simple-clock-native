package com.example.simpleclock.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryCyan,
    secondary = AccentAmber,
    tertiary = PrimaryCyanLight,
    background = BackgroundStart,
    surface = SurfaceDark,
    onPrimary = BackgroundEnd,
    onSecondary = BackgroundEnd,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

private val LightColorScheme = DarkColorScheme // Elegant Dark is forced

@Composable
fun SimpleClockTheme(
  darkTheme: Boolean = true, // Force dark theme for Elegant Dark theme
  dynamicColor: Boolean = false, // Disable dynamic colors to preserve designed look
  content: @Composable () -> Unit,
) {
  val colorScheme = DarkColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
