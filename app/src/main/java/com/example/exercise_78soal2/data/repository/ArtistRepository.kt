package com.example.exercise_78soal2.data.repository

import android.util.Log
import com.example.exercise_78soal2.ui.soal2.model.AlbumModel
import com.example.exercise_78soal2.ui.soal2.model.ArtistModel
import com.example.exercise_78soal2.ui.soal2.model.TrackModel
import com.example.exercise_78soal2.data.dto.ArtistDto
import com.example.exercise_78soal2.data.dto.AlbumDto
import com.example.exercise_78soal2.data.dto.TrackDto
import com.example.exercise_78soal2.data.service.TheAudioDbService
import kotlin.collections.emptyList

class ArtistRepository(
    private val service: TheAudioDbService
) {

    companion object {
        private const val TAG = "ArtistRepository"
    }

    suspend fun searchArtist(artistName: String): ArtistModel? {
        return try {
            val response = service.searchArtist(artistName)
            val artist = response.artists?.firstOrNull()

            if (artist != null) {
                artist.toArtist()
            } else {
                Log.e(TAG, "No artist found for: $artistName")
                null
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error searching artist: ${e.message}", e)
            null
        }
    }

    suspend fun getAlbums(artistName: String): List<AlbumModel> {
        return try {
            val response = service.searchAlbums(artistName)
            response.album?.mapNotNull { it.toAlbum() } ?: emptyList()
        } catch (e: Exception) {
            Log.e(TAG, "Error getting albums: ${e.message}", e)
            emptyList()
        }
    }

    suspend fun getAlbumDetail(albumId: String): AlbumModel? {
        return try {
            val response = service.getAlbumDetail(albumId)
            response.album?.firstOrNull()?.toAlbum()
        } catch (e: Exception) {
            Log.e(TAG, "Error getting album detail: ${e.message}", e)
            null
        }
    }

    suspend fun getAlbumTracks(albumId: String): List<TrackModel> {
        return try {
            val response = service.getAlbumTracks(albumId)
            response.track?.mapNotNull { it.toTrack() } ?: emptyList()
        } catch (e: Exception) {
            Log.e(TAG, "Error getting tracks: ${e.message}", e)
            emptyList()
        }
    }

    //function mapping
    private fun ArtistDto.toArtist(): ArtistModel? {
        return if (idArtist != null && strArtist != null) {
            ArtistModel(
                id = idArtist,
                name = strArtist,
                genre = strGenre ?: "Unknown",
                biography = strBiographyEN ?: "No biography available",
                thumbUrl = strArtistThumb,
                bannerUrl = strArtistBanner
            )
        } else null
    }

    private fun AlbumDto.toAlbum(): AlbumModel? {
        return if (idAlbum != null && strAlbum != null) {
            AlbumModel(
                id = idAlbum,
                title = strAlbum,
                artist = strArtist ?: "Unknown",
                year = intYearReleased ?: "Unknown",
                genre = strGenre ?: "Unknown",
                description = strDescriptionEN ?: "No description available",
                thumbUrl = strAlbumThumb
            )
        } else null
    }

    private fun TrackDto.toTrack(): TrackModel? {
        return if (idTrack != null && strTrack != null) {
            TrackModel(
                id = idTrack,
                title = strTrack,
                duration = formatDuration(intDuration)
            )
        } else null
    }

    private fun formatDuration(durationMs: String?): String {
        if (durationMs == null) return "0:00"

        val ms = durationMs.toLongOrNull() ?: return "0:00"
        val totalSeconds = ms / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60

        return "$minutes:${seconds.toString().padStart(2, '0')}"
    }
}