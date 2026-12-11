package com.example.myfirstapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CheerfulColorScheme = lightColorScheme(
    primary = HelloBlue,
    onPrimary = Color.White,
    secondary = TipAmber,
    onSecondary = Color.White,
    background = AppBackground,
    onBackground = DeepInk,
    surface = CardNeutral,
    onSurface = DeepInk,
    surfaceVariant = AppBackground,
    onSurfaceVariant = MutedInk,
    outline = CardNeutralBorder
)

@Composable
fun MyFirstAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CheerfulColorScheme,
        typography = AppTypography,
        content = content
    )
}
