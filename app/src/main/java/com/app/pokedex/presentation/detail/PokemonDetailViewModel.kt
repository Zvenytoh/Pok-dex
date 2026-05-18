package com.app.pokedex.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.domain.model.PokemonDetail
import com.app.pokedex.domain.usecase.AddFavoriteUseCase
import com.app.pokedex.domain.usecase.GetPokemonDetailUseCase
import com.app.pokedex.domain.usecase.IsPokemonFavoriteUseCase
import com.app.pokedex.domain.usecase.RemoveFavoriteUseCase
import com.app.pokedex.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getPokemonDetail: GetPokemonDetailUseCase,
    private val addFavorite: AddFavoriteUseCase,
    private val removeFavorite: RemoveFavoriteUseCase,
    private val isFavorite: IsPokemonFavoriteUseCase
) : ViewModel() {

    private val pokemonId: Int = checkNotNull(savedStateHandle["pokemonId"])

    private val _detailState = MutableStateFlow<UiState<PokemonDetail>>(UiState.Loading)
    val detailState: StateFlow<UiState<PokemonDetail>> = _detailState

    val isFavoriteState: StateFlow<Boolean> = isFavorite(pokemonId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    init {
        loadDetail()
    }

    fun loadDetail() {
        viewModelScope.launch {
            _detailState.value = UiState.Loading
            try {
                _detailState.value = UiState.Success(getPokemonDetail(pokemonId))
            } catch (e: Exception) {
                _detailState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun toggleFavorite() {
        val state = _detailState.value
        if (state !is UiState.Success) return
        val detail = state.data
        viewModelScope.launch {
            if (isFavoriteState.value) {
                removeFavorite(pokemonId)
            } else {
                addFavorite(
                    Pokemon(
                        id = detail.id,
                        name = detail.name,
                        spriteUrl = detail.officialArtworkUrl,
                        types = detail.types
                    )
                )
            }
        }
    }
}
