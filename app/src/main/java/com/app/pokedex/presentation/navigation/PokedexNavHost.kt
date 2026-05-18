package com.app.pokedex.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.app.pokedex.presentation.detail.PokemonDetailScreen
import com.app.pokedex.presentation.favorites.FavoritesScreen
import com.app.pokedex.presentation.list.PokemonListScreen
import com.app.pokedex.presentation.theme.PokedexInk
import com.app.pokedex.presentation.theme.PokedexPaper
import com.app.pokedex.presentation.theme.PokedexRed
import com.app.pokedex.presentation.theme.PokedexYellow

private const val ROUTE_LIST = "list"
private const val ROUTE_FAVORITES = "favorites"
private const val ROUTE_DETAIL = "detail/{pokemonId}"

private data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

@Composable
fun PokedexNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomNavItems = listOf(
        BottomNavItem(ROUTE_LIST, "Pokédex", Icons.AutoMirrored.Filled.List),
        BottomNavItem(ROUTE_FAVORITES, "Favoris", Icons.Default.Favorite)
    )

    val showBottomBar = currentDestination?.route?.startsWith("detail") == false

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            if (showBottomBar) {
                Row(
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(horizontal = 18.dp, vertical = 10.dp)
                        .shadow(24.dp, RoundedCornerShape(30.dp), spotColor = PokedexInk.copy(alpha = 0.18f))
                        .clip(RoundedCornerShape(30.dp))
                        .background(PokedexPaper.copy(alpha = 0.96f))
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        PremiumNavItem(
                            item = item,
                            selected = selected,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ROUTE_LIST,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(ROUTE_LIST) {
                PokemonListScreen(
                    onPokemonClick = { id ->
                        navController.navigate("detail/$id")
                    }
                )
            }
            composable(ROUTE_FAVORITES) {
                FavoritesScreen(
                    onPokemonClick = { id ->
                        navController.navigate("detail/$id")
                    }
                )
            }
            composable(
                route = ROUTE_DETAIL,
                arguments = listOf(navArgument("pokemonId") { type = NavType.IntType })
            ) {
                PokemonDetailScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}

@Composable
private fun PremiumNavItem(
    item: BottomNavItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val container = if (selected) PokedexRed else Color.Transparent
    val contentColor = if (selected) Color.White else PokedexInk.copy(alpha = 0.58f)

    Column(
        modifier = modifier
            .height(66.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(container)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.label,
            tint = contentColor,
            modifier = Modifier.size(if (selected) 28.dp else 25.dp)
        )
        Text(
            text = item.label,
            color = contentColor,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Bold,
            modifier = Modifier.padding(top = 3.dp)
        )
    }
}
