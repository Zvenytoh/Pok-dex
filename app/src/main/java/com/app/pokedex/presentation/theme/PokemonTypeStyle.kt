package com.app.pokedex.presentation.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

data class PokemonTypeStyle(
    val base: Color,
    val deep: Color,
    val soft: Color
) {
    val cardBrush: Brush
        get() = Brush.linearGradient(listOf(base, deep))
}

private val fallbackTypeStyle = PokemonTypeStyle(
    base = Color(0xFF6C8C82),
    deep = Color(0xFF314A45),
    soft = Color(0xFFE4EEE9)
)

private val typeStyles = mapOf(
    "normal" to PokemonTypeStyle(Color(0xFFA8A77A), Color(0xFF6F6B46), Color(0xFFF0EED9)),
    "fire" to PokemonTypeStyle(Color(0xFFFF8A3D), Color(0xFFC43E26), Color(0xFFFFE1D2)),
    "water" to PokemonTypeStyle(Color(0xFF4D96FF), Color(0xFF1D4F9E), Color(0xFFD8E9FF)),
    "electric" to PokemonTypeStyle(Color(0xFFFFD84D), Color(0xFFE09B16), Color(0xFFFFF2B8)),
    "grass" to PokemonTypeStyle(Color(0xFF62C96B), Color(0xFF2D7F4E), Color(0xFFDDF4DD)),
    "ice" to PokemonTypeStyle(Color(0xFF72D6D8), Color(0xFF32899B), Color(0xFFDDF7F8)),
    "fighting" to PokemonTypeStyle(Color(0xFFD34B3F), Color(0xFF84251E), Color(0xFFF8D7D2)),
    "poison" to PokemonTypeStyle(Color(0xFFA85AC7), Color(0xFF623278), Color(0xFFEEDDF6)),
    "ground" to PokemonTypeStyle(Color(0xFFE2B85F), Color(0xFF9C6E2B), Color(0xFFF5E7C7)),
    "flying" to PokemonTypeStyle(Color(0xFF98A9FF), Color(0xFF5367B8), Color(0xFFE3E7FF)),
    "psychic" to PokemonTypeStyle(Color(0xFFFF6FA5), Color(0xFFB83267), Color(0xFFFFD9E8)),
    "bug" to PokemonTypeStyle(Color(0xFFA9C93F), Color(0xFF637B1F), Color(0xFFEAF3C9)),
    "rock" to PokemonTypeStyle(Color(0xFFC5A05A), Color(0xFF806329), Color(0xFFEDE2C8)),
    "ghost" to PokemonTypeStyle(Color(0xFF7962B3), Color(0xFF40315F), Color(0xFFE3DCF3)),
    "dragon" to PokemonTypeStyle(Color(0xFF7B61FF), Color(0xFF3D2E9E), Color(0xFFE3DFFF)),
    "dark" to PokemonTypeStyle(Color(0xFF6E6258), Color(0xFF2D2724), Color(0xFFE3DDD8)),
    "steel" to PokemonTypeStyle(Color(0xFFB9BED8), Color(0xFF68708E), Color(0xFFE8EBF4)),
    "fairy" to PokemonTypeStyle(Color(0xFFFF9FC0), Color(0xFFC75280), Color(0xFFFFE2EC))
)

fun pokemonTypeStyle(type: String?): PokemonTypeStyle =
    typeStyles[type?.lowercase()] ?: fallbackTypeStyle

fun pokemonTypeLabel(type: String): String = when (type.lowercase()) {
    "normal" -> "Normal"
    "fire" -> "Feu"
    "water" -> "Eau"
    "electric" -> "Electrik"
    "grass" -> "Plante"
    "ice" -> "Glace"
    "fighting" -> "Combat"
    "poison" -> "Poison"
    "ground" -> "Sol"
    "flying" -> "Vol"
    "psychic" -> "Psy"
    "bug" -> "Insecte"
    "rock" -> "Roche"
    "ghost" -> "Spectre"
    "dragon" -> "Dragon"
    "dark" -> "Ténèbres"
    "steel" -> "Acier"
    "fairy" -> "Fée"
    else -> type.replaceFirstChar { it.uppercase() }
}
