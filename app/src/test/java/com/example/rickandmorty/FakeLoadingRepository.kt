package com.example.rickandmorty

import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.CharacterResponse
import com.example.rickandmorty.data.remote.model.Episode
import com.example.rickandmorty.data.remote.model.Location
import com.example.rickandmorty.data.repository.Repository
import kotlinx.coroutines.delay

class FakeLoadingRepository() : Repository {
    override suspend fun getCharacters(page: Int): CharacterResponse {
        throw NotImplementedError()
    }

    override suspend fun getCharacterDetail(id: Int): Character {
        delay(1_000)
        return Character(
            id = id,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "",
            gender = "Male",
            image = "",
            location = Location("Earth")
        )
    }

    override suspend fun getCharacterEpisode(id: Int): Episode {
        delay(1_000)
        return Episode(1, "Pilot")
    }
}