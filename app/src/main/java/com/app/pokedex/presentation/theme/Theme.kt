package com.app.pokedex.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PokedexRed = Color(0xFFE33535)
val PokedexDeepRed = Color(0xFF9D1F2A)
val PokedexInk = Color(0xFF161A23)
val PokedexCream = Color(0xFFFFF7EA)
val PokedexPaper = Color(0xFFFFFBF4)
val PokedexBlue = Color(0xFF2F6BFF)
val PokedexYellow = Color(0xFFFFCB3D)

private val LightColors = lightColorScheme(
    primary = PokedexRed,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD8D8),
    onPrimaryContainer = PokedexDeepRed,
    secondary = PokedexBlue,
    tertiary = PokedexYellow,
    background = PokedexCream,
    onBackground = PokedexInk,
    surface = PokedexPaper,
    onSurface = PokedexInk,
    surfaceVariant = Color(0xFFF4E8D8),
    outline = Color(0xFF807166)
)

@Composable
fun PokedexTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
