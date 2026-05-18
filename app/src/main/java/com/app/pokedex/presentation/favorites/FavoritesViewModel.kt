package com.app.pokedex.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.domain.usecase.GetFavoritesUseCase
import com.app.pokedex.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    getFavorites: GetFavoritesUseCase
) : ViewModel() {

    val favoritesState: StateFlow<UiState<List<Pokemon>>> = getFavorites()
        .map<List<Pokemon>, UiState<List<Pokemon>>> { UiState.Success(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState.Loading)
}
