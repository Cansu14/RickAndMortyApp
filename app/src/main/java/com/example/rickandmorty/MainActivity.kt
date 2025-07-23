package com.example.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.example.rickandmorty.data.CharacterRepository
import com.example.rickandmorty.ui.screen.CharacterScreen
import com.example.rickandmorty.ui.theme.RickAndMortyTheme
import com.example.rickandmorty.viewmodel.RickAndMortyViewmodel

class MainActivity : ComponentActivity() {
    val repository = CharacterRepository()
    val viewModel = RickAndMortyViewmodel(repository)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RickAndMortyTheme {
                CharacterScreen(viewModel)
            }
        }
    }
}


