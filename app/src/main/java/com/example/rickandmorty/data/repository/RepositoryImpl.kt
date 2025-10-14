package com.example.rickandmorty.data.repository

import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.CharacterResponse
import com.example.rickandmorty.data.remote.model.Episode
import com.example.rickandmorty.data.remote.api.RickAndMortyApi

class RepositoryImpl(
    private val apiService: RickAndMortyApi,
) : Repository {
    override suspend fun getCharacterDetail(id: Int): Character {
        return apiService.getCharacterDetail(id)
    }

    override suspend fun getCharacters(page: Int): CharacterResponse {
        return apiService.getCharacters(page)
    }

    override suspend fun getCharacterEpisode(id: Int): Episode {
        return apiService.getCharacterEpisode(id)
    }
}