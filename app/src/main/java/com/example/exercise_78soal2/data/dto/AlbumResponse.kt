package com.example.exercise_78soal2.data.dto

import com.google.gson.annotations.SerializedName

data class AlbumResponse(
    @SerializedName("album")
    val album: List<AlbumDto>?
)

