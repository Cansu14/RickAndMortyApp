package com.example.rickandmorty

import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.CharacterResponse
import com.example.rickandmorty.data.remote.model.Episode
import com.example.rickandmorty.data.remote.model.Location
import com.example.rickandmorty.data.repository.Repository

class FakeDataRepository() : Repository {
    override suspend fun getCharacters(page: Int): CharacterResponse {
        throw NotImplementedError()
    }

    override suspend fun getCharacterDetail(id: Int): Character {
        return Character(
            1,
            "Rick Sanchez",
            "Alive",
            "Human",
            "",
            "Male",
            "",
            Location("Earth")
        )
    }

    override suspend fun getCharacterEpisode(id: Int): Episode {
        return Episode(
            1,"Pilot"
        )
    }
}