package com.app.pokedex.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.domain.usecase.GetPokemonDetailUseCase
import com.app.pokedex.domain.usecase.GetPokemonListUseCase
import com.app.pokedex.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val getPokemonList: GetPokemonListUseCase,
    private val getPokemonDetail: GetPokemonDetailUseCase
) : ViewModel() {

    private val _listState = MutableStateFlow<UiState<List<Pokemon>>>(UiState.Loading)
    private val _searchQuery = MutableStateFlow("")
    private val _selectedType = MutableStateFlow<String?>(null)

    val searchQuery: StateFlow<String> = _searchQuery
    val selectedType: StateFlow<String?> = _selectedType

    val filteredList: StateFlow<UiState<List<Pokemon>>> = combine(
        _listState, _searchQuery, _selectedType
    ) { state, query, type ->
        when (state) {
            is UiState.Success -> {
                val filtered = state.data
                    .filter { query.isBlank() || it.name.contains(query, ignoreCase = true) }
                    .filter { type == null || it.types.contains(type) }
                UiState.Success(filtered)
            }
            else -> state
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState.Loading)

    val availableTypes: StateFlow<List<String>> = _listState
        .combine(MutableStateFlow(Unit)) { state, _ ->
            if (state is UiState.Success) {
                state.data.flatMap { it.types }.distinct().sorted()
            } else emptyList()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        loadPokemon()
    }

    fun loadPokemon() {
        viewModelScope.launch {
            _listState.value = UiState.Loading
            try {
                val list = getPokemonList(100, 0)
                val enriched = list.map { pokemon ->
                    try {
                        val detail = getPokemonDetail(pokemon.id)
                        pokemon.copy(types = detail.types)
                    } catch (e: Exception) {
                        pokemon
                    }
                }
                _listState.value = UiState.Success(enriched)
            } catch (e: Exception) {
                _listState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onTypeSelected(type: String?) {
        _selectedType.value = type
    }
}
