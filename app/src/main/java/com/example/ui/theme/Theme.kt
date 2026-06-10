package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = GoldPure,
    onPrimary = DeepVelvetBg,
    primaryContainer = GoldDark,
    onPrimaryContainer = PremiumTextPrimary,
    secondary = GoldLight,
    onSecondary = DeepVelvetBg,
    background = DeepVelvetBg,
    onBackground = PremiumTextPrimary,
    surface = DeepVelvetSurface,
    onSurface = PremiumTextPrimary,
    outline = PremiumBorder
  )

private val LightColorScheme =
  lightColorScheme(
    primary = GoldPure,
    onPrimary = DeepVelvetBg,
    primaryContainer = GoldDark,
    onPrimaryContainer = PremiumTextPrimary,
    secondary = GoldLight,
    onSecondary = DeepVelvetBg,
    background = DeepVelvetBg,
    onBackground = PremiumTextPrimary,
    surface = DeepVelvetSurface,
    onSurface = PremiumTextPrimary,
    outline = PremiumBorder
  )

@Composable
fun GoldPaymentsTheme(
  darkTheme: Boolean = true, // Force premium dark mode for luxury experience
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else DarkColorScheme // Enforce high-end dark velvet by default

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Dynamic color is available on Android 12+
  dynamicColor: Boolean = true,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> darkColorScheme(primary = Purple80, secondary = PurpleGrey80, tertiary = Pink80)
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
