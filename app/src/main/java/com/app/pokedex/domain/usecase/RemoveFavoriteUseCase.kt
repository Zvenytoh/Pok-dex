package com.app.pokedex.domain.usecase

import com.app.pokedex.domain.repository.PokemonRepository
import javax.inject.Inject

class RemoveFavoriteUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(pokemonId: Int) = repository.removeFavorite(pokemonId)
}
