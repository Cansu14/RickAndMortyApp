package com.example.rickandmorty

import com.example.rickandmorty.util.MainDispatcherRule
import com.example.rickandmorty.viewmodel.CharacterDetailViewmodel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test


@OptIn(ExperimentalCoroutinesApi::class)
class CharacterDetailViewmodelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `fetchCharacter returns character and episode when success`() = runTest {
        val viewmodel = CharacterDetailViewmodel(FakeDataRepository())

        viewmodel.fetchCharacter(1)
        advanceUntilIdle()

        val state = viewmodel.uiState.value

        assertNotNull(state.data)
        val (character, episode) = state.data!!

        assertEquals("Rick Sanchez", character.name)
        assertEquals("Pilot", episode.name)
        assertNull(state.error)
    }

    @Test
    fun `fetchCharacter returns error text when state is error`() = runTest {
        val viewmodel = CharacterDetailViewmodel(FakeErrorRepository())

        viewmodel.fetchCharacter(1)
        advanceUntilIdle()

        val state = viewmodel.uiState.value

        assertNotNull(state.error)
        assertEquals("Episode not found", state.error)
        assertNull(state.data)
    }

    @Test
    fun `fetchCharacter returns loading text when data is loading`() = runTest {
        val viewmodel = CharacterDetailViewmodel(FakeLoadingRepository())

        viewmodel.fetchCharacter(1)
        advanceTimeBy(1)
        val state = viewmodel.uiState.value

        assertTrue(state.isLoading)
        assertNull(state.data)
        assertNull(state.error)
    }
}