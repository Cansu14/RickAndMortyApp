package com.example.rickandmorty.data

class CharacterRepository {
    suspend fun getCharacters() : CharacterResponse{
        return RetrofitInstance.api.getCharacters()
    }
}