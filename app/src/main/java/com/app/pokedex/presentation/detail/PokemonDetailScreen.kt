package com.app.pokedex.presentation.detail

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.app.pokedex.domain.model.PokemonDetail
import com.app.pokedex.presentation.components.PremiumBackground
import com.app.pokedex.presentation.components.PremiumState
import com.app.pokedex.presentation.components.TypeBadge
import com.app.pokedex.presentation.theme.PokedexInk
import com.app.pokedex.presentation.theme.PokedexPaper
import com.app.pokedex.presentation.theme.PokedexRed
import com.app.pokedex.presentation.theme.PokemonTypeStyle
import com.app.pokedex.presentation.theme.pokemonTypeStyle
import com.app.pokedex.util.UiState

@Composable
fun PokemonDetailScreen(
    onBack: () -> Unit,
    viewModel: PokemonDetailViewModel = hiltViewModel()
) {
    val state by viewModel.detailState.collectAsStateWithLifecycle()
    val isFavorite by viewModel.isFavoriteState.collectAsStateWithLifecycle()

    Scaffold(containerColor = Color.Transparent) { padding ->
        PremiumBackground {
            when (val s = state) {
                is UiState.Loading -> Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator(color = PokedexRed) }

                is UiState.Error -> Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(18.dp),
                    contentAlignment = Alignment.Center
                ) {
                    PremiumState(
                        title = "Fiche indisponible",
                        message = "Impossible de charger les détails de ce Pokémon.",
                        action = "Réessayer",
                        onAction = viewModel::loadDetail
                    )
                }

                is UiState.Success<PokemonDetail> -> DetailContent(
                    detail = s.data,
                    isFavorite = isFavorite,
                    onBack = onBack,
                    onFavoriteClick = viewModel::toggleFavorite,
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

@Composable
private fun DetailContent(
    detail: PokemonDetail,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val style = pokemonTypeStyle(detail.types.firstOrNull())

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        DetailHero(
            detail = detail,
            style = style,
            isFavorite = isFavorite,
            onBack = onBack,
            onFavoriteClick = onFavoriteClick
        )
        Column(
            modifier = Modifier
                .offset(y = (-24).dp)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            MeasurementPanel(detail = detail)
            StatsPanel(detail = detail, style = style)
        }
    }
}

@Composable
private fun DetailHero(
    detail: PokemonDetail,
    style: PokemonTypeStyle,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 34.dp, bottomEnd = 34.dp))
            .background(style.cardBrush)
            .padding(start = 18.dp, top = 18.dp, end = 18.dp, bottom = 34.dp)
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            drawCircle(
                color = Color.White.copy(alpha = 0.16f),
                radius = size.width * 0.42f,
                center = Offset(size.width * 0.94f, size.height * 0.18f)
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.08f),
                radius = size.width * 0.28f,
                center = Offset(size.width * 0.10f, size.height * 0.82f)
            )
        }

        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeroIconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = Color.White)
                }
                HeroIconButton(onClick = onFavoriteClick) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris",
                        tint = Color.White
                    )
                }
            }
            Spacer(Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "#${detail.id.toString().padStart(3, '0')}",
                        color = Color.White.copy(alpha = 0.78f),
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = detail.name.replaceFirstChar { it.uppercase() },
                        color = Color.White,
                        fontSize = 36.sp,
                        lineHeight = 38.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        detail.types.forEach { TypeBadge(type = it, elevated = true) }
                    }
                }
                AsyncImage(
                    model = detail.officialArtworkUrl,
                    contentDescription = detail.name,
                    modifier = Modifier
                        .weight(0.82f)
                        .aspectRatio(1f)
                )
            }
        }
    }
}

@Composable
private fun HeroIconButton(
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .shadow(10.dp, RoundedCornerShape(18.dp), spotColor = Color.Black.copy(alpha = 0.18f))
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(alpha = 0.18f))
    ) {
        content()
    }
}

@Composable
private fun MeasurementPanel(detail: PokemonDetail) {
    PremiumPanel(title = "Mensurations") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            InfoTile(label = "Taille", value = "${detail.height / 10.0} m", modifier = Modifier.weight(1f))
            InfoTile(label = "Poids", value = "${detail.weight / 10.0} kg", modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun StatsPanel(detail: PokemonDetail, style: PokemonTypeStyle) {
    PremiumPanel(title = "Stats de base") {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            detail.stats.forEach { stat ->
                StatRow(stat = stat, style = style)
            }
        }
    }
}

@Composable
private fun PremiumPanel(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(16.dp, RoundedCornerShape(28.dp), spotColor = Color.Black.copy(alpha = 0.08f))
            .clip(RoundedCornerShape(28.dp))
            .background(PokedexPaper)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = title,
            color = PokedexInk,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )
        content()
    }
}

@Composable
private fun InfoTile(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(PokedexInk.copy(alpha = 0.05f))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = value, color = PokedexInk, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp)
        Text(
            text = label,
            color = PokedexInk.copy(alpha = 0.58f),
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
private fun StatRow(stat: PokemonDetail.Stat, style: PokemonTypeStyle) {
    val target = (stat.value / 255f).coerceIn(0f, 1f)
    val progress by animateFloatAsState(targetValue = target, label = "stat-${stat.name}")
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = statLabel(stat.name),
                color = PokedexInk,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stat.value.toString(),
                color = PokedexInk.copy(alpha = 0.64f),
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.End
            )
        }
        LinearProgressIndicator(
            progress = { progress },
            color = style.base,
            trackColor = style.soft,
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(50))
        )
    }
}

private fun statLabel(name: String): String = when (name) {
    "hp" -> "PV"
    "attack" -> "Attaque"
    "defense" -> "Défense"
    "special-attack" -> "Att. Spé"
    "special-defense" -> "Déf. Spé"
    "speed" -> "Vitesse"
    else -> name.replaceFirstChar { it.uppercase() }
}
