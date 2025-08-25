package com.example.rickandmorty.data

import javax.inject.Inject

class CharacterRepository @Inject constructor(
    private val apiService : RickAndMortyApi
){
    suspend fun getCharacters() = apiService.getCharacters()
}