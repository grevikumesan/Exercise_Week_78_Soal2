package com.example.exercise_78soal2.ui.soal2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exercise_78soal2.data.repository.ArtistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AlbumDetailViewModel(
    private val repository: ArtistRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AlbumDetailUiState>(AlbumDetailUiState.Loading)
    val uiState: StateFlow<AlbumDetailUiState> = _uiState.asStateFlow()

    fun loadAlbumDetail(albumId: String) {
        viewModelScope.launch {
            _uiState.value = AlbumDetailUiState.Loading

            val album = repository.getAlbumDetail(albumId)

            if (album != null) {
                val tracks = repository.getAlbumTracks(albumId)
                _uiState.value = AlbumDetailUiState.Success(album, tracks)
            } else {
                _uiState.value = AlbumDetailUiState.Error("Album not found")
            }
        }
    }
}