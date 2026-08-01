package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
  primary = EmeraldLight,
  onPrimary = Color.Black,
  primaryContainer = EmeraldDark,
  onPrimaryContainer = Color.White,
  secondary = GoldAccent,
  onSecondary = Color.Black,
  secondaryContainer = NavySurface,
  onSecondaryContainer = Color.White,
  tertiary = GoldAccent,
  background = NavyDark,
  surface = NavySurface,
  surfaceVariant = NavyLight,
  onBackground = Color.White,
  onSurface = Color.White,
  onSurfaceVariant = Color(0xFF94A3B8)
)

private val LightColorScheme = lightColorScheme(
  primary = EmeraldPrimary,
  onPrimary = Color.White,
  primaryContainer = EmeraldContainer,
  onPrimaryContainer = OnEmeraldContainer,
  secondary = NavyDark,
  onSecondary = Color.White,
  secondaryContainer = GoldContainer,
  onSecondaryContainer = Color(0xFF78350F),
  tertiary = GoldAccent,
  background = BackgroundLight,
  surface = SurfaceLight,
  surfaceVariant = SurfaceVariantLight,
  onBackground = TextPrimaryDark,
  onSurface = TextPrimaryDark,
  onSurfaceVariant = TextSecondaryDark
)

@Composable
fun RupeeRootsTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

