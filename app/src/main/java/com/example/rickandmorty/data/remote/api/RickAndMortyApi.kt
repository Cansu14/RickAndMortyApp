package com.example.rickandmorty.data.remote.api

import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.CharacterResponse
import com.example.rickandmorty.data.remote.model.Episode
import retrofit2.http.GET
import retrofit2.http.Path

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(
        @retrofit2.http.Query("page") page: Int = 1,
    ): CharacterResponse

    @GET("character/{id}")
    suspend fun getCharacterDetail(@Path("id") id: Int): Character

    @GET("episode/{id}")
    suspend fun getCharacterEpisode(@Path("id") id: Int): Episode
}