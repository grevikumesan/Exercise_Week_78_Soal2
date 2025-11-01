package com.example.exercise_78soal2.data.dto

import com.google.gson.annotations.SerializedName

data class TrackResponse(
    @SerializedName("track")
    val track: List<TrackDto>?
)

