package com.example.rickandmorty

import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.CharacterResponse
import com.example.rickandmorty.data.remote.model.Episode
import com.example.rickandmorty.data.remote.model.Location
import com.example.rickandmorty.data.repository.Repository

class FakePagingRepository : Repository {
    override suspend fun getCharacters(page: Int): CharacterResponse {
        return CharacterResponse(
            results = listOf(
                Character(
                    id = 1,
                    name = "Rick",
                    status = "Alive",
                    species = "Human",
                    type = "",
                    gender = "Male",
                    image = "",
                    location = Location("Earth")
                )
            )
        )
    }

    override suspend fun getCharacterDetail(id: Int): Character {
        throw NotImplementedError()
    }

    override suspend fun getCharacterEpisode(id: Int): Episode {
        throw NotImplementedError()
    }

}