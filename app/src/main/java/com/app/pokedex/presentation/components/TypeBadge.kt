package com.app.pokedex.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.pokedex.presentation.theme.pokemonTypeLabel
import com.app.pokedex.presentation.theme.pokemonTypeStyle

@Composable
fun TypeBadge(
    type: String,
    modifier: Modifier = Modifier,
    elevated: Boolean = false
) {
    val style = pokemonTypeStyle(type)
    Text(
        text = pokemonTypeLabel(type),
        color = Color.White,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        modifier = modifier
            .then(
                if (elevated) {
                    Modifier.shadow(8.dp, RoundedCornerShape(50))
                } else {
                    Modifier
                }
            )
            .background(style.deep.copy(alpha = 0.92f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    )
}
