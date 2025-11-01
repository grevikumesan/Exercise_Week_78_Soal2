package com.example.exercise_78soal2.data.dto

import com.google.gson.annotations.SerializedName

data class ArtistDto(
    @SerializedName("idArtist")
    val idArtist: String?,

    @SerializedName("strArtist")
    val strArtist: String?,

    @SerializedName("strGenre")
    val strGenre: String?,

    @SerializedName("strBiographyEN")
    val strBiographyEN: String?,

    @SerializedName("strArtistThumb")
    val strArtistThumb: String?,

    @SerializedName("strArtistBanner")
    val strArtistBanner: String?
)