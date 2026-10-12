package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
  primary = BrandPrimary,
  onPrimary = Color.White,
  primaryContainer = Color(0xFFCCFBF1),
  onPrimaryContainer = Color(0xFF115E59),
  secondary = BrandSecondary,
  onSecondary = Color.White,
  secondaryContainer = Color(0xFFE0F2FE),
  onSecondaryContainer = Color(0xFF0369A1),
  tertiary = BrandGold,
  onTertiary = Color.White,
  background = LightBg,
  onBackground = LightTextPrimary,
  surface = LightSurface,
  onSurface = LightTextPrimary,
  surfaceVariant = LightSurfaceVariant,
  onSurfaceVariant = LightTextSecondary,
  outline = LightBorder,
  error = StatusDanger,
  onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
  primary = BrandPrimaryVariant,
  onPrimary = Color(0xFF042F2E),
  primaryContainer = Color(0xFF115E59),
  onPrimaryContainer = Color(0xFFCCFBF1),
  secondary = Color(0xFF38BDF8),
  onSecondary = Color(0xFF0C4A6E),
  secondaryContainer = Color(0xFF075985),
  onSecondaryContainer = Color(0xFFE0F2FE),
  tertiary = Color(0xFFFBBF24),
  onTertiary = Color(0xFF78350F),
  background = DarkBg,
  onBackground = DarkTextPrimary,
  surface = DarkSurface,
  onSurface = DarkTextPrimary,
  surfaceVariant = DarkSurfaceVariant,
  onSurfaceVariant = DarkTextSecondary,
  outline = DarkBorder,
  error = StatusDanger,
  onError = Color.White
)

@Composable
fun BioMedTechTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    content = content
  )
}
