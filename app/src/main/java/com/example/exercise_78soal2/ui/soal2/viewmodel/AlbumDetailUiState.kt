package com.example.exercise_78soal2.ui.soal2.viewmodel

import com.example.exercise_78soal2.ui.soal2.model.AlbumModel
import com.example.exercise_78soal2.ui.soal2.model.TrackModel

sealed interface AlbumDetailUiState {
    object Loading : AlbumDetailUiState
    data class Success(
        val album: AlbumModel,
        val tracks: List<TrackModel>
    ) : AlbumDetailUiState
    data class Error(val message: String) : AlbumDetailUiState
}