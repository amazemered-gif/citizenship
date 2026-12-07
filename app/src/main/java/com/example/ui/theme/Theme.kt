package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val NordicLightColorScheme = lightColorScheme(
  primary = NordicPrimary,
  onPrimary = NordicOnPrimary,
  primaryContainer = NordicPrimaryContainer,
  onPrimaryContainer = NordicOnPrimaryContainer,

  secondary = NordicSecondary,
  onSecondary = NordicOnSecondary,
  secondaryContainer = NordicSecondaryContainer,
  onSecondaryContainer = NordicOnSecondaryContainer,

  tertiary = NordicTertiary,
  onTertiary = NordicOnTertiary,
  tertiaryContainer = NordicTertiaryContainer,
  onTertiaryContainer = NordicOnTertiaryContainer,

  background = NordicBackgroundLight,
  onBackground = NordicOnSurfaceLight,
  surface = NordicSurfaceLight,
  onSurface = NordicOnSurfaceLight,
  surfaceVariant = NordicSurfaceVariantLight,
  onSurfaceVariant = NordicOnSurfaceVariantLight,
  outline = NordicOutlineLight,
)

private val NordicDarkColorScheme = darkColorScheme(
  primary = NordicPrimaryDark,
  onPrimary = NordicOnPrimaryDark,
  primaryContainer = NordicPrimaryContainerDark,
  onPrimaryContainer = NordicOnPrimaryContainerDark,

  secondary = NordicSecondaryDark,
  onSecondary = NordicOnSecondaryDark,
  secondaryContainer = NordicSecondaryContainerDark,
  onSecondaryContainer = NordicOnSecondaryContainerDark,

  tertiary = NordicTertiaryDark,
  onTertiary = NordicOnTertiaryDark,
  tertiaryContainer = NordicTertiaryContainerDark,
  onTertiaryContainer = NordicOnTertiaryContainerDark,

  background = NordicBackgroundDark,
  onBackground = NordicOnSurfaceDark,
  surface = NordicSurfaceDark,
  onSurface = NordicOnSurfaceDark,
  surfaceVariant = NordicSurfaceVariantDark,
  onSurfaceVariant = NordicOnSurfaceVariantDark,
  outline = NordicOutlineDark,
)

@Composable
fun SuomiKoeTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) NordicDarkColorScheme else NordicLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}
