package com.example.artspace.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ArtSpaceViewModelTest {

    private val viewModel = ArtSpaceViewModel()

    @Test
    fun initialState_FirstArtworkSelected() {
        val state = viewModel.uiState.value
        assertEquals(0, state.currentIndex)
        assertEquals(4, viewModel.artworks.size)
    }

    @Test
    fun showNext_MovesToNextArtwork() {
        viewModel.showNext()
        assertEquals(1, viewModel.uiState.value.currentIndex)

        viewModel.showNext()
        assertEquals(2, viewModel.uiState.value.currentIndex)
    }

    @Test
    fun showNext_AtLastArtwork_IndexNotChanged() {
        repeat(3) { viewModel.showNext() }
        val lastIndex = viewModel.artworks.lastIndex
        assertEquals(lastIndex, viewModel.uiState.value.currentIndex)

        viewModel.showNext()
        assertEquals(lastIndex, viewModel.uiState.value.currentIndex)
        assertFalse(viewModel.uiState.value.currentIndex > lastIndex)
    }

    @Test
    fun showPrevious_AtFirstArtwork_IndexNotChanged() {
        assertEquals(0, viewModel.uiState.value.currentIndex)
        viewModel.showPrevious()
        assertEquals(0, viewModel.uiState.value.currentIndex)
        assertTrue(viewModel.uiState.value.currentIndex >= 0)
    }

    @Test
    fun showPrevious_ReturnsToPreviousArtwork() {
        viewModel.showNext()
        viewModel.showNext()
        viewModel.showPrevious()
        assertEquals(1, viewModel.uiState.value.currentIndex)
    }
}
