package com.example.rickandmorty

import com.example.rickandmorty.util.MainDispatcherRule
import com.example.rickandmorty.viewmodel.CharacterListViewmodel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CharacterListViewmodelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `fetchAllCharacters returns data when success`() = runTest {
        val viewModel = CharacterListViewmodel(FakePagingRepository())

        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertNotNull(state.data)
        assertNull(state.error)
    }

}