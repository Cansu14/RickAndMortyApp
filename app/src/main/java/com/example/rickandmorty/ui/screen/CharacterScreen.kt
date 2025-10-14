package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontFamily
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.ui.theme.Dimens.CardContentPad
import com.example.rickandmorty.ui.theme.Dimens.CardHeight
import com.example.rickandmorty.ui.theme.Dimens.PaddingMid
import com.example.rickandmorty.ui.theme.Dimens.LazyColumnPad
import com.example.rickandmorty.ui.theme.LightGreen
import com.example.rickandmorty.ui.theme.SoftYellow
import com.example.rickandmorty.viewmodel.CharacterListViewmodel

@Composable
fun CharacterScreen(viewmodel: CharacterListViewmodel, onClick: (Int) -> Unit) {
    val state by viewmodel.uiState.collectAsState()
    val lazyPagingItems: LazyPagingItems<Character>? = state.data?.collectAsLazyPagingItems()

    when {
        lazyPagingItems == null -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Loading...")
            }
        }

        lazyPagingItems.loadState.refresh is LoadState.Error -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Error : ${state.error}")
            }
        }

        else -> {
            LazyColumn(
                modifier = Modifier
                    .background(LightGreen)
                    .padding(bottom = LazyColumnPad, top = LazyColumnPad)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(lazyPagingItems.itemCount) { index ->
                    val character = lazyPagingItems[index]
                    character?.let { CharacterCard(it, onClick) }
                }
            }
        }
    }
}


@Composable
fun CharacterCard(character: Character, onClick: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .padding(PaddingMid)
            .fillMaxSize()
            .clickable { onClick(character.id) }) {
        Row(
            modifier = Modifier
                .background(SoftYellow)
                .fillMaxWidth()
                .height(CardHeight)
        ) {
            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                modifier = Modifier.fillMaxHeight()
            )

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(CardContentPad),
                verticalArrangement = Arrangement.Center
            ) {
                val characterInfo = listOf(
                    "Name" to character.name,
                    "Gender" to character.gender,
                    "Status" to character.status
                )
                characterInfo.forEach { (label, value) ->
                    Text(text = label, Modifier.alpha(0.5f), fontFamily = FontFamily.Monospace)
                    Text(text = value, fontFamily = FontFamily.Monospace)
                }
            }
        }
    }
}

