package com.example.exercise_78soal2.ui.soal2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exercise_78soal2.data.repository.ArtistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ArtistViewModel(
    private val repository: ArtistRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ArtistUiState>(ArtistUiState.Loading)
    val uiState: StateFlow<ArtistUiState> = _uiState.asStateFlow()

    fun loadArtist(artistName: String) {
        viewModelScope.launch {
            _uiState.value = ArtistUiState.Loading

            val artist = repository.searchArtist(artistName)

            if (artist != null) {
                val albums = repository.getAlbums(artistName)
                _uiState.value = ArtistUiState.Success(artist, albums)
            } else {
                _uiState.value = ArtistUiState.Error("Artist not found")
            }
        }
    }
}