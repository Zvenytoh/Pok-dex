package com.app.pokedex.presentation.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.presentation.components.PokemonCard
import com.app.pokedex.presentation.components.PremiumBackground
import com.app.pokedex.presentation.components.PremiumState
import com.app.pokedex.presentation.theme.PokedexDeepRed
import com.app.pokedex.presentation.theme.PokedexInk
import com.app.pokedex.presentation.theme.PokedexPaper
import com.app.pokedex.presentation.theme.PokedexRed
import com.app.pokedex.util.UiState

@Composable
fun FavoritesScreen(
    onPokemonClick: (Int) -> Unit,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val state by viewModel.favoritesState.collectAsStateWithLifecycle()
    val count = (state as? UiState.Success<List<Pokemon>>)?.data?.size ?: 0

    Scaffold(containerColor = Color.Transparent) { padding ->
        PremiumBackground {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(start = 18.dp, top = 18.dp, end = 18.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item { FavoritesHeader(count = count) }

                when (val s = state) {
                    is UiState.Loading -> item {
                        PremiumState(
                            title = "Ouverture de la boîte",
                            message = "Chargement de tes Pokémon favoris...",
                            loading = true
                        )
                    }

                    is UiState.Error -> item {
                        PremiumState(
                            title = "Favoris indisponibles",
                            message = s.message
                        )
                    }

                    is UiState.Success<List<Pokemon>> -> {
                        if (s.data.isEmpty()) {
                            item {
                                EmptyFavorites()
                            }
                        } else {
                            items(s.data, key = { it.id }) { pokemon ->
                                PokemonCard(
                                    pokemon = pokemon,
                                    onClick = { onPokemonClick(pokemon.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FavoritesHeader(count: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(18.dp, RoundedCornerShape(30.dp), spotColor = PokedexDeepRed.copy(alpha = 0.16f))
            .clip(RoundedCornerShape(30.dp))
            .background(PokedexPaper)
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(PokedexRed.copy(alpha = 0.12f))
                .padding(14.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Favorite, contentDescription = null, tint = PokedexRed)
        }
        Column {
            Text(
                text = "Favoris",
                color = PokedexInk,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "$count Pokémon sauvegardé${if (count > 1) "s" else ""}",
                color = PokedexInk.copy(alpha = 0.62f),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun EmptyFavorites() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(32.dp))
            .background(PokedexPaper)
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(PokedexRed.copy(alpha = 0.10f))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Filled.Favorite,
                contentDescription = null,
                tint = PokedexRed.copy(alpha = 0.82f)
            )
        }
        Spacer(Modifier.height(18.dp))
        Text(
            text = "Ta collection est vide",
            color = PokedexInk,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 22.sp
        )
        Text(
            text = "Ajoute un Pokémon depuis sa fiche pour le retrouver ici instantanément.",
            color = PokedexInk.copy(alpha = 0.64f),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
