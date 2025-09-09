package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.example.rickandmorty.viewmodel.RickAndMortyViewmodel
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage


@Composable
fun DetailScreen(viewmodel: RickAndMortyViewmodel) {
    val character by viewmodel.character.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(character?.name ?: "")
        AsyncImage(
            model = character?.image,
            contentDescription = character?.name,
            modifier = Modifier.fillMaxWidth()
        )
        Text(character?.id.toString())
        Text(character?.gender ?: "-")
        Text(character?.type ?: "-")
        Text(character?.species ?: "-")
        Text(character?.location?.name ?: "-")
    }
}