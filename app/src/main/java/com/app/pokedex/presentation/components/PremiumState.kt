package com.app.pokedex.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.pokedex.presentation.theme.PokedexBlue
import com.app.pokedex.presentation.theme.PokedexInk
import com.app.pokedex.presentation.theme.PokedexPaper
import com.app.pokedex.presentation.theme.PokedexRed

@Composable
fun PremiumState(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    loading: Boolean = false,
    action: String? = null,
    onAction: (() -> Unit)? = null
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(PokedexPaper)
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(PokedexRed.copy(alpha = 0.10f))
                .padding(18.dp),
            contentAlignment = Alignment.Center
        ) {
            if (loading) {
                CircularProgressIndicator(color = PokedexRed)
            } else {
                Text("!", color = PokedexRed, fontWeight = FontWeight.Black, fontSize = 24.sp)
            }
        }
        Text(
            text = title,
            color = PokedexInk,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = message,
            color = PokedexInk.copy(alpha = 0.66f),
            textAlign = TextAlign.Center
        )
        if (action != null && onAction != null) {
            TextButton(onClick = onAction) {
                Text(action, color = PokedexBlue, fontWeight = FontWeight.Bold)
            }
        }
    }
}
