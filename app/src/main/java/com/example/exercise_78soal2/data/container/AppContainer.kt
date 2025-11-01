package com.example.exercise_78soal2.data.container

import com.example.exercise_78soal2.data.repository.ArtistRepository
import com.example.exercise_78soal2.data.service.TheAudioDbService
import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {

    companion object {
        private const val BASE_URL = "https://www.theaudiodb.com/api/v1/json/123/"

        @Volatile
        private var INSTANCE: AppContainer? = null

        fun getInstance(): AppContainer {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: AppContainer().also { INSTANCE = it }
            }
        }
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
        .build()

    private val service: TheAudioDbService by lazy {
        retrofit.create(TheAudioDbService::class.java)
    }

    val artistRepository: ArtistRepository by lazy {
        ArtistRepository(service)
    }
}