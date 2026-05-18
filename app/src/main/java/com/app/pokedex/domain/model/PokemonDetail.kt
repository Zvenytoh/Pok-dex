package com.app.pokedex.domain.model

data class PokemonDetail(
    val id: Int,
    val name: String,
    val officialArtworkUrl: String,
    val types: List<String>,
    val height: Int,
    val weight: Int,
    val stats: List<Stat>
) {
    data class Stat(val name: String, val value: Int)
}
