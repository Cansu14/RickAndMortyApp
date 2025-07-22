package com.example.rickandmorty.data

data class CharacterResponse(
    val results : List<Character>
)

data class Character(
    val id: Int,
    val name: String,
    val status : String,
    val gender: String,
    val image: String
)