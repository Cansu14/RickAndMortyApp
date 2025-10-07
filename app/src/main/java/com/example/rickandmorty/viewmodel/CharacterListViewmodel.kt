package com.example.rickandmorty.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.repository.Repository
import com.example.rickandmorty.ui.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterListViewmodel @Inject constructor(
    private val repository: Repository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState<List<Character>>())
    val uiState: StateFlow<UiState<List<Character>>> = _uiState

    init {
        fetchAllCharacters()
    }

    fun fetchAllCharacters() {
        viewModelScope.launch {
            _uiState.value = UiState(isLoading = true)
            try {
                val response = repository.getCharacters()
                _uiState.value = UiState(
                    data = response.results
                )
                Log.d("CharacterList", "FETCHED")
            } catch (e: Exception) {
                _uiState.value = UiState(
                    error = e.message
                )
                Log.e("CharacterList", "ERROR")
            }
        }
    }

}