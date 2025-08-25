package com.example.rickandmorty.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.Character
import com.example.rickandmorty.data.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RickAndMortyViewmodel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel(){
    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters

    init {
        fetchCharacters()
    }

    fun fetchCharacters(){
        viewModelScope.launch {
            try {
                val response=repository.getCharacters()
                _characters.value=response.results
                Log.d("CharacterViewModel","FETCHED")
            } catch (e: Exception){
                Log.e("CharacterViewModel","ERROR")
            }
        }
    }
}