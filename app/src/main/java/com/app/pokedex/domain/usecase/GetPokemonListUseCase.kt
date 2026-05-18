package com.app.pokedex.domain.usecase

import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonListUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(limit: Int = 100, offset: Int = 0): List<Pokemon> =
        repository.getPokemonList(limit, offset)
}
