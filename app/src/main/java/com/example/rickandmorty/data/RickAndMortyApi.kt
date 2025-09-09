package com.example.rickandmorty.data

import retrofit2.http.GET
import retrofit2.http.Path

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters() : CharacterResponse
    @GET("character/{id}")
    suspend fun getCharacterDetail(@Path("id")id: Int) : Character
}