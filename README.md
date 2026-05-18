# Pokédex Android App

A native Android Pokédex app built with Kotlin and Jetpack Compose, consuming the [PokéAPI](https://pokeapi.co/).

## Features

- **Pokédex List** — Browse the first 100 Pokémon with sprite, number, name, and type badges
- **Search** — Case-insensitive live search by name
- **Type Filter** — Filter chips to narrow by Pokémon type (client-side, no extra API call)
- **Detail Screen** — Official artwork, number, name, types, height/weight, and animated base-stat bars
- **Favorites** — Persist and manage favorite Pokémon via Room; auto-updates via Flow
- **Offline favorites** — Saved Pokémon are available without a network connection
- **Bottom navigation** — Two tabs (Pokédex / Favorites) + detail screen

## Stack & Versions

| Library | Version |
|---|---|
| Kotlin | 1.9.23 |
| AGP | 8.3.2 |
| Jetpack Compose BOM | 2024.05.00 |
| Compose Material 3 | BOM-managed |
| Jetpack Navigation | 2.7.7 |
| Hilt | 2.51.1 |
| Room | 2.6.1 |
| Retrofit | 2.11.0 |
| Coil | 2.6.0 |
| Coroutines | 1.8.0 |

## Architecture

**MVVM + Clean Architecture** with three layers:

```
com.app.pokedex/
├── data/
│   ├── remote/       # Retrofit service + JSON DTOs
│   ├── local/        # Room database, DAO, Entity
│   └── repository/   # PokemonRepositoryImpl
├── domain/
│   ├── model/        # Pokemon, PokemonDetail (pure Kotlin, no Android deps)
│   ├── repository/   # PokemonRepository interface
│   └── usecase/      # One use-case per action
├── presentation/
│   ├── list/         # PokemonListViewModel + PokemonListScreen
│   ├── detail/       # PokemonDetailViewModel + PokemonDetailScreen
│   ├── favorites/    # FavoritesViewModel + FavoritesScreen
│   ├── navigation/   # Bottom nav + NavHost
│   ├── components/   # PokemonCard, TypeBadge
│   └── theme/        # MaterialTheme setup
└── di/               # Hilt modules (Network, Database, Repository)
```

**Rationale:**
- The `domain` layer has zero Android/framework imports — fully unit-testable in isolation.
- `PokemonRepository` is an interface in `domain/`; the `data/` implementation is injected by Hilt, making it trivially swappable (e.g. for tests with a fake repository).
- `StateFlow<UiState<T>>` is the single source of truth for every screen; the sealed `UiState` (Loading | Success | Error) eliminates impossible UI states.
- Room `Flow<List<…>>` in the Favorites tab means the UI reacts automatically to database changes without polling.
- All network and database calls run on background threads via Kotlin Coroutines; the Main Thread is only used for UI updates.

## Building

1. Clone the repo
2. Open in Android Studio Iguana (2023.2+) or newer
3. Sync Gradle and run on an emulator or device (API 26+)

No API keys required — PokéAPI is open and unauthenticated.

## Screenshots

| Pokédex List | Type Filter | Detail | Favorites |
|---|---|---|---|
| *(list screen)* | *(filter chips)* | *(artwork + stats)* | *(empty state)* |
