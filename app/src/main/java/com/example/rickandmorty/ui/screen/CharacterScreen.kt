package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.rickandmorty.data.Character
import com.example.rickandmorty.viewmodel.RickAndMortyViewmodel

@Composable
fun CharacterScreen(viewmodel: RickAndMortyViewmodel) {
    val characters by viewmodel.characters.collectAsState()
    LazyColumn(
        modifier = Modifier
            .background(Color(0xFFebfcec))
            .padding(bottom = 32.dp, top = 32.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(characters) { character ->
            CharacterCard(character)
        }
    }
}


@Composable
fun CharacterCard(character: Character) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .background(Color(0xFFfffca6))
                .fillMaxWidth()
                .height(220.dp)
        ) {
            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                modifier = Modifier.fillMaxHeight()
            )

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(start = 4.dp),
                verticalArrangement = Arrangement.Center
            ) {
                val characterInfo = listOf(
                    "Name" to character.name,
                    "Gender" to character.gender,
                    "Status" to character.status,
                    "İd" to character.id.toString()
                )
                characterInfo.forEach { (label, value) ->
                    Text(text = label, Modifier.alpha(0.5f), fontSize = 16.sp)
                    Text(text = value)
                }
            }
        }
    }
}

