package com.algodrill.concerts.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DzArtistSearchResponse(
    val data: List<DzArtist> = emptyList(),
)

@Serializable
data class DzArtist(
    val id: Long = 0,
    val name: String = "",
    @SerialName("picture_medium") val pictureMedium: String = "",
    @SerialName("picture_xl") val pictureXl: String = "",
)

@Serializable
data class DzAlbumListResponse(
    val data: List<DzAlbum> = emptyList(),
)

@Serializable
data class DzAlbum(
    val id: Long = 0,
    @SerialName("genre_id") val genreId: Int = 0,
)

@Serializable
data class DzTrackSearchResponse(val data: List<DzTrack> = emptyList())

@Serializable
data class DzTrack(
    val id: Long = 0,
    val title: String = "",
    val album: DzTrackAlbum = DzTrackAlbum(),
)

@Serializable
data class DzTrackAlbum(
    val id: Long = 0,
    val title: String = "",
    @SerialName("cover_small") val coverSmall: String = "",
)
