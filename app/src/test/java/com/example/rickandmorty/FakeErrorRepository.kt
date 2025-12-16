package com.example.rickandmorty

import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.CharacterResponse
import com.example.rickandmorty.data.remote.model.Episode
import com.example.rickandmorty.data.repository.Repository

class FakeErrorRepository() : Repository {
    override suspend fun getCharacters(page: Int): CharacterResponse {
        throw RuntimeException("Network error")
    }

    override suspend fun getCharacterDetail(id: Int): Character {
        throw RuntimeException("Character not found")
    }

    override suspend fun getCharacterEpisode(id: Int): Episode {
        throw RuntimeException("Episode not found")
    }
}