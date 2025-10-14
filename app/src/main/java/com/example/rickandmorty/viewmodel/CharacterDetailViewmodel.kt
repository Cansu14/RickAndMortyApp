package com.example.rickandmorty.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.remote.model.Episode
import com.example.rickandmorty.data.repository.Repository
import com.example.rickandmorty.ui.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class CharacterDetailViewmodel @Inject constructor(
    private val repository: Repository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState<Pair<Character, Episode>>())
    val uiState: StateFlow<UiState<Pair<Character, Episode>>> = _uiState

    fun fetchCharacter(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = UiState(isLoading = true)
            try {
                val episode = repository.getCharacterEpisode(id)
                val character = repository.getCharacterDetail(id)
                withContext(Dispatchers.Main) {
                    _uiState.value = UiState(data = character to episode)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    _uiState.value = UiState(error = e.message)
                }
                Log.e("Details", "ERROR")
            }
        }
    }
}