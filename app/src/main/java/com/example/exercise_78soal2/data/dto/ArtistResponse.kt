package com.example.exercise_78soal2.data.dto

import com.google.gson.annotations.SerializedName

data class ArtistResponse(
    @SerializedName("artists")
    val artists: List<ArtistDto>?
)

