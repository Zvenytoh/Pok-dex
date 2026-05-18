package com.app.pokedex.domain.usecase

import com.app.pokedex.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class IsPokemonFavoriteUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    operator fun invoke(pokemonId: Int): Flow<Boolean> = repository.isFavorite(pokemonId)
}
