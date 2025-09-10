package com.example.rickandmorty.data

import javax.inject.Inject

class CharacterRepository @Inject constructor(
    private val apiService: RickAndMortyApi
) {
    suspend fun getCharacters() = apiService.getCharacters()
    suspend fun getCharacterDetail(id: Int) = apiService.getCharacterDetail(id)
    suspend fun getCharacterEpisode(id: Int)=apiService.getCharacterEpisode(id)
}