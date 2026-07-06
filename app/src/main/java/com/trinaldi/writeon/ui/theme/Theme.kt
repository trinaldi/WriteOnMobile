package com.trinaldi.writeon.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Nord8,
    onPrimary = Nord0,

    secondary = Nord9,
    onSecondary = Nord0,

    tertiary = Nord15,
    onTertiary = Nord0,

    background = Nord0,
    onBackground = Nord6,

    surface = Nord1,
    onSurface = Nord6,

    error = Nord11,
    onError = Nord6
)
private val LightColorScheme = lightColorScheme(
    primary = Nord10,
    onPrimary = Nord6,

    secondary = Nord9,
    onSecondary = Nord6,

    tertiary = Nord15,
    onTertiary = Nord6,

    background = Nord6,
    onBackground = Nord0,

    surface = Nord5,
    onSurface = Nord0,

    error = Nord11,
    onError = Nord6
)
@Composable
fun WriteOnTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}