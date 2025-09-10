package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.example.rickandmorty.viewmodel.RickAndMortyViewmodel
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import coil.compose.AsyncImage
import com.example.rickandmorty.ui.theme.Dimens.CardContentPad
import com.example.rickandmorty.ui.theme.Dimens.Clip
import com.example.rickandmorty.ui.theme.Dimens.NameFontSize
import com.example.rickandmorty.ui.theme.Dimens.PaddingMid
import com.example.rickandmorty.ui.theme.LightGreen
import com.example.rickandmorty.ui.theme.SoftYellow


@Composable
fun DetailScreen(viewmodel: RickAndMortyViewmodel) {
    val character by viewmodel.character.collectAsState()
    val episode by viewmodel.episode.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGreen),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = " ${character?.name} ",
            fontFamily = FontFamily.Monospace, fontSize = NameFontSize,
            modifier = Modifier.clip(RoundedCornerShape(Clip)).background(SoftYellow)
        )

        AsyncImage(
            model = character?.image,
            contentDescription = character?.name,
            modifier = Modifier
                .fillMaxWidth()
                .padding(PaddingMid)
                .clip(RoundedCornerShape(Clip))
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(PaddingMid),
            colors = CardDefaults.cardColors(
                containerColor = SoftYellow
            )
        ) {

            val characterDetail = listOf(
                "Id" to character?.id,
                "Species" to character?.species,
                "Location" to character?.location?.name,
                "Episode" to episode?.name,
                "Type" to character?.type,
            )

            characterDetail.forEach { (label, value) ->
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.padding(CardContentPad)
                ) {
                    Text("$label : ", fontFamily = FontFamily.Serif)
                    Text(text = value.toString(), fontFamily = FontFamily.Serif)
                }
            }
        }
    }
}