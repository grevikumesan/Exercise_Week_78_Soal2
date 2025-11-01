package com.example.exercise_78soal2.ui.soal2.viewmodel


import com.example.exercise_78soal2.ui.soal2.model.AlbumModel
import com.example.exercise_78soal2.ui.soal2.model.ArtistModel

sealed interface ArtistUiState {
    object Loading : ArtistUiState
    data class Success(
        val artist: ArtistModel,
        val albums: List<AlbumModel>
    ) : ArtistUiState
    data class Error(val message: String) : ArtistUiState
}