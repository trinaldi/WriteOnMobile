package com.trinaldi.writeon.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Nord8,
    onPrimary = Nord0,
    primaryContainer = Nord9,
    onPrimaryContainer = Nord0,

    secondary = Nord9,
    onSecondary = Nord0,

    tertiary = Nord15,
    onTertiary = Nord0,

    background = Nord0,
    onBackground = Nord6,

    surface = Nord1,
    onSurface = Nord6,

    surfaceVariant = Nord2,
    onSurfaceVariant = Nord4,

    outline = Nord3,
    outlineVariant = Nord2,

    error = Nord11,
    onError = Nord6,
    errorContainer = Nord11,
    onErrorContainer = Nord0
)

private val LightColorScheme = lightColorScheme(
    primary = Nord10,
    onPrimary = Nord6,
    primaryContainer = Nord8,
    onPrimaryContainer = Nord0,

    secondary = Nord9,
    onSecondary = Nord0,

    tertiary = Nord15,
    onTertiary = Nord6,

    background = Nord6,
    onBackground = Nord0,

    surface = Nord5,
    onSurface = Nord0,

    surfaceVariant = Nord4,
    onSurfaceVariant = Nord3,

    outline = Nord3,
    outlineVariant = Nord4,

    error = Nord11,
    onError = Nord6,
    errorContainer = Nord11,
    onErrorContainer = Nord6
)

@Composable
fun WriteOnTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}