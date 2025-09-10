package com.example.rickandmorty.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.Character
import com.example.rickandmorty.data.CharacterRepository
import com.example.rickandmorty.data.Episode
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

    private val _character = MutableStateFlow<Character?>(null)
    val character : StateFlow<Character?> = _character

    private val _episode= MutableStateFlow<Episode?>(null)
    val episode : StateFlow<Episode?> = _episode

    init {
        fetchAllCharacters()
    }

    fun fetchAllCharacters(){
        viewModelScope.launch {
            try {
                _characters.value=repository.getCharacters().results
                Log.d("CharacterList","FETCHED")
            } catch (e: Exception){
                Log.e("CharacterList","ERROR")
            }
        }
    }

    fun fetchCharacter(id: Int){
        viewModelScope.launch {
            try {
                _episode.value=repository.getCharacterEpisode(id)
                _character.value=repository.getCharacterDetail(id)
            }catch (e: Exception){
                Log.e("Details","ERROR")
            }
        }
    }

}