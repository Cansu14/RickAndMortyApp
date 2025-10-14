package com.example.rickandmorty.data.repository

import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.CharacterResponse
import com.example.rickandmorty.data.remote.model.Episode

interface Repository {
    suspend fun getCharacters(page:Int): CharacterResponse
    suspend fun getCharacterDetail(id: Int): Character
    suspend fun getCharacterEpisode(id: Int): Episode
}