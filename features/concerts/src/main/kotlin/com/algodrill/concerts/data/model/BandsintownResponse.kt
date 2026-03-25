package com.algodrill.concerts.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BitEvent(
    val id: String = "",
    val datetime: String = "",
    val title: String = "",
    val url: String = "",
    val artist: BitArtist = BitArtist(),
    val venue: BitVenue = BitVenue(),
    val lineup: List<String> = emptyList(),
    val offers: List<BitOffer> = emptyList(),
)

@Serializable
data class BitArtist(
    val id: String = "",
    val name: String = "",
    @SerialName("image_url") val imageUrl: String = "",
    @SerialName("thumb_url") val thumbUrl: String = "",
)

@Serializable
data class BitVenue(
    val name: String = "",
    val city: String = "",
    val country: String = "",
    val region: String = "",
    val latitude: String = "",
    val longitude: String = "",
    val location: String = "",
)

@Serializable
data class BitOffer(
    val type: String = "",
    val url: String = "",
    val status: String = "",
)
