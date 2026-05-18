package com.app.pokedex.domain.repository

import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.domain.model.PokemonDetail
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    suspend fun getPokemonList(limit: Int, offset: Int): List<Pokemon>
    suspend fun getPokemonDetail(id: Int): PokemonDetail
    fun getFavorites(): Flow<List<Pokemon>>
    suspend fun addFavorite(pokemon: Pokemon)
    suspend fun removeFavorite(pokemonId: Int)
    fun isFavorite(pokemonId: Int): Flow<Boolean>
}
