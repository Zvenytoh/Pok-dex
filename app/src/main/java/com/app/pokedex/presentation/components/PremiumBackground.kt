package com.app.pokedex.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.app.pokedex.presentation.theme.PokedexCream
import com.app.pokedex.presentation.theme.PokedexDeepRed
import com.app.pokedex.presentation.theme.PokedexRed

@Composable
fun PremiumBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFFFFBF4), PokedexCream, Color(0xFFF6E8D4))
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = PokedexRed.copy(alpha = 0.10f),
                radius = size.minDimension * 0.42f,
                center = Offset(size.width * 0.95f, size.height * 0.05f)
            )
            drawCircle(
                color = PokedexDeepRed.copy(alpha = 0.05f),
                radius = size.minDimension * 0.55f,
                center = Offset(size.width * -0.05f, size.height * 0.92f)
            )
        }
        content()
    }
}
