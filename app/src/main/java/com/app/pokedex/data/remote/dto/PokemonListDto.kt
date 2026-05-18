package com.app.pokedex.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PokemonListResponse(
    val count: Int,
    val results: List<PokemonListItem>
)

data class PokemonListItem(
    val name: String,
    val url: String
) {
    fun extractId(): Int {
        return url.trimEnd('/').substringAfterLast('/').toInt()
    }
}
