package com.example.rickandmorty.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rickandmorty.ui.screen.CharacterScreen
import com.example.rickandmorty.ui.screen.DetailScreen
import com.example.rickandmorty.viewmodel.RickAndMortyViewmodel

@Composable
fun NavGraph(viewmodel: RickAndMortyViewmodel = hiltViewModel()) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ("character_list")
    ) {
        composable("character_list") {
            CharacterScreen(
                viewmodel,
                onClick = { id -> navController.navigate("detail/$id") }
            )
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            backStackEntry ->
            val id=backStackEntry.arguments?.getInt("id") ?: 1

            LaunchedEffect(id) {
                viewmodel.fetchCharacter(id)
            }
            DetailScreen(viewmodel)
        }
    }
}