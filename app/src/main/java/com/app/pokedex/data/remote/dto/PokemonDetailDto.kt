package com.app.pokedex.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<TypeSlot>,
    val stats: List<StatSlot>,
    val sprites: Sprites
) {
    data class TypeSlot(val type: TypeInfo)
    data class TypeInfo(val name: String)

    data class StatSlot(
        @SerializedName("base_stat") val baseStat: Int,
        val stat: StatInfo
    )
    data class StatInfo(val name: String)

    data class Sprites(
        @SerializedName("other") val other: OtherSprites,
        @SerializedName("front_default") val frontDefault: String?
    )
    data class OtherSprites(
        @SerializedName("official-artwork") val officialArtwork: OfficialArtwork
    )
    data class OfficialArtwork(
        @SerializedName("front_default") val frontDefault: String?
    )
}
