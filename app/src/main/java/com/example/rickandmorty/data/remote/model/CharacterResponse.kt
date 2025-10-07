package com.example.rickandmorty.data.remote.model

data class CharacterResponse(
    val results: List<Character>,
)

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String?,
    val type: String,
    val gender: String,
    val image: String,
    val location: Location,
)

data class Location(
    val name: String,
)

data class Episode(
    val id: Int,
    val name: String,
)