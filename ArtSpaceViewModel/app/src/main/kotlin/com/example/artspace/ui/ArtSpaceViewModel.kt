package com.example.artspace.ui

import androidx.lifecycle.ViewModel
import com.example.artspace.data.ArtworkSource
import com.example.artspace.model.Artwork
import com.example.artspace.ui.ArtSpaceViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ArtSpaceViewModel : ViewModel() {

    val artworks: List<Artwork> = ArtworkSource.artworks

    private val _uiState = MutableStateFlow(ArtSpaceUiState())
    val uiState: StateFlow<ArtSpaceUiState> = _uiState.asStateFlow()

    fun showPrevious() {
        _uiState.update { state ->
            if (state.currentIndex > 0) {
                state.copy(currentIndex = state.currentIndex - 1)
            } else {
                state
            }
        }
    }

    fun showNext() {
        _uiState.update { state ->
            if (state.currentIndex < artworks.lastIndex) {
                state.copy(currentIndex = state.currentIndex + 1)
            } else {
                state
            }
        }
    }
}
