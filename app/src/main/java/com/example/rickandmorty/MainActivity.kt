package com.example.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState

import com.example.rickandmorty.data.CharacterRepository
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
                CharacterListScreen(viewModel)
            }
        }
    }
}

@Composable
fun CharacterListScreen(viewmodel: RickAndMortyViewmodel) {
    val characters by viewmodel.characters.collectAsState()

    if (characters.isEmpty()) {
        Text(text = "Loading...")
    } else {
        LazyColumn {
            items(characters) { character ->
                Text(text = character.name)
            }
        }
    }
}
