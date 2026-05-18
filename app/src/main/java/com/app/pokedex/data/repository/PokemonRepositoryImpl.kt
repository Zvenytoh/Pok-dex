package com.app.pokedex.data.repository

import com.app.pokedex.data.local.FavoritePokemonDao
import com.app.pokedex.data.local.FavoritePokemonEntity
import com.app.pokedex.data.remote.PokeApiService
import com.app.pokedex.domain.model.Pokemon
import com.app.pokedex.domain.model.PokemonDetail
import com.app.pokedex.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val api: PokeApiService,
    private val dao: FavoritePokemonDao
) : PokemonRepository {

    override suspend fun getPokemonList(limit: Int, offset: Int): List<Pokemon> {
        val response = api.getPokemonList(limit, offset)
        return response.results.map { item ->
            val id = item.extractId()
            Pokemon(
                id = id,
                name = item.name,
                spriteUrl = spriteUrl(id),
                types = emptyList()
            )
        }
    }

    override suspend fun getPokemonDetail(id: Int): PokemonDetail {
        val dto = api.getPokemonDetail(id)
        return PokemonDetail(
            id = dto.id,
            name = dto.name,
            officialArtworkUrl = dto.sprites.other.officialArtwork.frontDefault
                ?: spriteUrl(dto.id),
            types = dto.types.map { it.type.name },
            height = dto.height,
            weight = dto.weight,
            stats = dto.stats.map { PokemonDetail.Stat(it.stat.name, it.baseStat) }
        )
    }

    override fun getFavorites(): Flow<List<Pokemon>> =
        dao.getAll().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun addFavorite(pokemon: Pokemon) {
        dao.insert(pokemon.toEntity())
    }

    override suspend fun removeFavorite(pokemonId: Int) {
        dao.delete(pokemonId)
    }

    override fun isFavorite(pokemonId: Int): Flow<Boolean> =
        dao.isFavorite(pokemonId)

    private fun spriteUrl(id: Int) =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"

    private fun FavoritePokemonEntity.toDomain() = Pokemon(
        id = id,
        name = name,
        spriteUrl = spriteUrl,
        types = types.split(",").filter { it.isNotEmpty() }
    )

    private fun Pokemon.toEntity() = FavoritePokemonEntity(
        id = id,
        name = name,
        spriteUrl = spriteUrl,
        types = types.joinToString(",")
    )
}
