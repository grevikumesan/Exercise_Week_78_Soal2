package com.example.exercise_78soal2.data.dto

import com.google.gson.annotations.SerializedName

data class TrackDto(
    @SerializedName("idTrack")
    val idTrack: String?,

    @SerializedName("strTrack")
    val strTrack: String?,

    @SerializedName("intDuration")
    val intDuration: String?
)