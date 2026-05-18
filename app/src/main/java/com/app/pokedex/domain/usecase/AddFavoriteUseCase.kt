package com.app.pokedex.domain.usecase

import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.domain.repository.PokemonRepository
import javax.inject.Inject

class AddFavoriteUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(pokemon: Pokemon) = repository.addFavorite(pokemon)
}
