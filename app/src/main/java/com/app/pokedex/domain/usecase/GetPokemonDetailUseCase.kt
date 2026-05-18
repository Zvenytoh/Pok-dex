package com.app.pokedex.domain.usecase

import com.app.pokedex.domain.model.PokemonDetail
import com.app.pokedex.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonDetailUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(id: Int): PokemonDetail =
        repository.getPokemonDetail(id)
}
