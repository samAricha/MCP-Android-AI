package com.teka.mcpandroidai.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.teka.tsela.ui.theme.md_theme_light_background
import com.teka.tsela.ui.theme.md_theme_light_error
import com.teka.tsela.ui.theme.md_theme_light_errorContainer
import com.teka.tsela.ui.theme.md_theme_light_inverseOnSurface
import com.teka.tsela.ui.theme.md_theme_light_inversePrimary
import com.teka.tsela.ui.theme.md_theme_light_inverseSurface
import com.teka.tsela.ui.theme.md_theme_light_onBackground
import com.teka.tsela.ui.theme.md_theme_light_onError
import com.teka.tsela.ui.theme.md_theme_light_onErrorContainer
import com.teka.tsela.ui.theme.md_theme_light_onPrimary
import com.teka.tsela.ui.theme.md_theme_light_onPrimaryContainer
import com.teka.tsela.ui.theme.md_theme_light_onSecondary
import com.teka.tsela.ui.theme.md_theme_light_onSecondaryContainer
import com.teka.tsela.ui.theme.md_theme_light_onSurface
import com.teka.tsela.ui.theme.md_theme_light_onSurfaceVariant
import com.teka.tsela.ui.theme.md_theme_light_onTertiary
import com.teka.tsela.ui.theme.md_theme_light_onTertiaryContainer
import com.teka.tsela.ui.theme.md_theme_light_outline
import com.teka.tsela.ui.theme.md_theme_light_outlineVariant
import com.teka.tsela.ui.theme.md_theme_light_primary
import com.teka.tsela.ui.theme.md_theme_light_primaryContainer
import com.teka.tsela.ui.theme.md_theme_light_scrim
import com.teka.tsela.ui.theme.md_theme_light_secondary
import com.teka.tsela.ui.theme.md_theme_light_secondaryContainer
import com.teka.tsela.ui.theme.md_theme_light_surface
import com.teka.tsela.ui.theme.md_theme_light_surfaceTint
import com.teka.tsela.ui.theme.md_theme_light_surfaceVariant
import com.teka.tsela.ui.theme.md_theme_light_tertiary
import com.teka.tsela.ui.theme.md_theme_light_tertiaryContainer

private val LightColors = lightColorScheme(
    primary = md_theme_light_primary,
    onPrimary = md_theme_light_onPrimary,
    primaryContainer = md_theme_light_primaryContainer,
    onPrimaryContainer = md_theme_light_onPrimaryContainer,
    secondary = md_theme_light_secondary,
    onSecondary = md_theme_light_onSecondary,
    secondaryContainer = md_theme_light_secondaryContainer,
    onSecondaryContainer = md_theme_light_onSecondaryContainer,
    tertiary = md_theme_light_tertiary,
    onTertiary = md_theme_light_onTertiary,
    tertiaryContainer = md_theme_light_tertiaryContainer,
    onTertiaryContainer = md_theme_light_onTertiaryContainer,
    error = md_theme_light_error,
    errorContainer = md_theme_light_errorContainer,
    onError = md_theme_light_onError,
    onErrorContainer = md_theme_light_onErrorContainer,
    background = md_theme_light_background,
    onBackground = md_theme_light_onBackground,
    surface = md_theme_light_surface,
    onSurface = md_theme_light_onSurface,
    surfaceVariant = md_theme_light_surfaceVariant,
    onSurfaceVariant = md_theme_light_onSurfaceVariant,
    outline = md_theme_light_outline,
    inverseOnSurface = md_theme_light_inverseOnSurface,
    inverseSurface = md_theme_light_inverseSurface,
    inversePrimary = md_theme_light_inversePrimary,
    surfaceTint = md_theme_light_surfaceTint,
    outlineVariant = md_theme_light_outlineVariant,
    scrim = md_theme_light_scrim,
)

@Composable
fun MCPAndroidAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> LightColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = customTypography,
        content = content
    )
}