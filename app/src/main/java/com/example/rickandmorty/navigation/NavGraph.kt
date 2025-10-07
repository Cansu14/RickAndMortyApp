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
import com.example.rickandmorty.viewmodel.CharacterDetailViewmodel
import com.example.rickandmorty.viewmodel.CharacterListViewmodel

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ("character_list")
    ) {
        composable("character_list") {
            val listViewModel: CharacterListViewmodel = hiltViewModel()
            CharacterScreen(
                viewmodel = listViewModel,
                onClick = { id -> navController.navigate("detail/$id") }
            )
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 1
            val detailViewModel: CharacterDetailViewmodel = hiltViewModel()

            LaunchedEffect(id) {
                detailViewModel.fetchCharacter(id)
            }
            DetailScreen(viewmodel = detailViewModel)
        }
    }
}