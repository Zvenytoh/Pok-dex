package com.app.pokedex.presentation.list

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.app.pokedex.presentation.theme.pokemonTypeLabel
import com.app.pokedex.presentation.theme.pokemonTypeStyle
import com.app.pokedex.util.UiState

@Composable
fun PokemonListScreen(
    onPokemonClick: (Int) -> Unit,
    viewModel: PokemonListViewModel = hiltViewModel()
) {
    val filteredState by viewModel.filteredList.collectAsStateWithLifecycle()
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedType by viewModel.selectedType.collectAsStateWithLifecycle()
    val types by viewModel.availableTypes.collectAsStateWithLifecycle()
    val count = (filteredState as? UiState.Success<List<Pokemon>>)?.data?.size ?: 0

    Scaffold(containerColor = Color.Transparent) { padding ->
        PremiumBackground {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(start = 18.dp, top = 18.dp, end = 18.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    PokedexHeader(
                        count = count,
                        query = query,
                        onQueryChange = viewModel::onSearchQueryChange,
                        onClear = { viewModel.onSearchQueryChange("") }
                    )
                }

                item {
                    TypeFilterRow(
                        types = types,
                        selectedType = selectedType,
                        onTypeSelected = viewModel::onTypeSelected
                    )
                }

                when (val state = filteredState) {
                    is UiState.Loading -> item {
                        PremiumState(
                            title = "Chargement du Pokédex",
                            message = "Synchronisation des données Pokémon...",
                            loading = true
                        )
                    }

                    is UiState.Error -> item {
                        PremiumState(
                            title = "Connexion impossible",
                            message = "Le Pokédex n'arrive pas à récupérer les données.",
                            action = "Réessayer",
                            onAction = viewModel::loadPokemon
                        )
                    }

                    is UiState.Success<List<Pokemon>> -> {
                        if (state.data.isEmpty()) {
                            item {
                                PremiumState(
                                    title = "Aucun Pokémon trouvé",
                                    message = "Essaie une autre recherche ou retire le filtre actif."
                                )
                            }
                        } else {
                            items(state.data, key = { it.id }) { pokemon ->
                                AnimatedVisibility(visible = true) {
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
}

@Composable
private fun PokedexHeader(
    count: Int,
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(20.dp, RoundedCornerShape(32.dp), spotColor = PokedexDeepRed.copy(alpha = 0.18f))
            .clip(RoundedCornerShape(32.dp))
            .background(PokedexRed)
            .padding(20.dp)
    ) {
        Text(
            text = "POKÉDEX",
            color = Color.White.copy(alpha = 0.70f),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Black
        )
        Text(
            text = "Explore les Pokémon",
            color = Color.White,
            fontSize = 30.sp,
            lineHeight = 32.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "$count résultat${if (count > 1) "s" else ""} dans le radar",
            color = Color.White.copy(alpha = 0.82f),
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Rechercher un Pokémon") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = onClear) {
                        Icon(Icons.Default.Clear, contentDescription = "Effacer")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(22.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = PokedexPaper,
                unfocusedContainerColor = PokedexPaper,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedTextColor = PokedexInk,
                unfocusedTextColor = PokedexInk
            )
        )
    }
}

@Composable
private fun TypeFilterRow(
    types: List<String>,
    selectedType: String?,
    onTypeSelected: (String?) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 2.dp)
    ) {
        item {
            TypeFilterChip(
                label = "Tous",
                selected = selectedType == null,
                background = PokedexInk,
                onClick = { onTypeSelected(null) }
            )
        }
        items(types) { type ->
            val style = pokemonTypeStyle(type)
            TypeFilterChip(
                label = pokemonTypeLabel(type),
                selected = selectedType == type,
                background = style.base,
                onClick = { onTypeSelected(if (selectedType == type) null else type) }
            )
        }
    }
}

@Composable
private fun TypeFilterChip(
    label: String,
    selected: Boolean,
    background: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .shadow(if (selected) 12.dp else 0.dp, RoundedCornerShape(50), spotColor = background.copy(alpha = 0.35f))
            .clip(RoundedCornerShape(50))
            .background(if (selected) background else PokedexPaper)
            .clickable(onClick = onClick)
            .padding(horizontal = 15.dp, vertical = 9.dp)
    ) {
        Text(
            text = label,
            color = if (selected) Color.White else PokedexInk,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
    }
}
