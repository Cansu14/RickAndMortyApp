package com.example.rickandmorty.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.rickandmorty.data.paging.CharacterPagingSource
import com.example.rickandmorty.data.remote.model.Character
import com.example.rickandmorty.data.repository.Repository
import com.example.rickandmorty.ui.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class CharacterListViewmodel @Inject constructor(
    private val repository: Repository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState<Flow<PagingData<Character>>>())
    val uiState: StateFlow<UiState<Flow<PagingData<Character>>>> = _uiState

    init {
        fetchAllCharacters()
    }

    fun fetchAllCharacters() {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = UiState(isLoading = true)
            try {
                val pagingFlow: Flow<PagingData<Character>> = Pager(
                    config = PagingConfig(
                        pageSize = 20,
                        enablePlaceholders = false
                    ),
                    pagingSourceFactory = { CharacterPagingSource(repository) }
                ).flow
                    .cachedIn(viewModelScope)

                withContext(Dispatchers.Main) {
                    _uiState.value = UiState(
                        data = pagingFlow,
                        isLoading = false
                    )
                }
                Log.d("CharacterList", "FETCHED")
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    _uiState.value = UiState(
                        error = e.message
                    )
                }
                Log.e("CharacterList", "ERROR")
            }
        }
    }

}