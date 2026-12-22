package com.gestionu.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = BleuFonce,
    secondary = BleuSecondaire,
    error = RougeErreur,
    background = FondClair,
    surface = FondClair
)

private val DarkColors = darkColorScheme(
    primary = BleuSecondaire,
    secondary = BleuSecondaire,
    error = RougeErreur,
    background = FondSombre,
    surface = SurfaceSombre,
    onBackground = TexteClair,
    onSurface = TexteClair
)

@Composable
fun GestionUTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
