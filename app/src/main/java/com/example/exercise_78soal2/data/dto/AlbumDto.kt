package com.example.exercise_78soal2.data.dto

import com.google.gson.annotations.SerializedName

data class AlbumDto(
    @SerializedName("idAlbum")
    val idAlbum: String?,

    @SerializedName("strAlbum")
    val strAlbum: String?,

    @SerializedName("strArtist")
    val strArtist: String?,

    @SerializedName("intYearReleased")
    val intYearReleased: String?,

    @SerializedName("strGenre")
    val strGenre: String?,

    @SerializedName("strDescriptionEN")
    val strDescriptionEN: String?,

    @SerializedName("strAlbumThumb")
    val strAlbumThumb: String?
)