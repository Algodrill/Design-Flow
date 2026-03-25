package com.algodrill.concerts.data.model

import kotlinx.serialization.Serializable

// ── Setlists ────────────────────────────────────────────────────────

@Serializable
data class SfSetlistsResponse(
    val type: String = "",
    val itemsPerPage: Int = 20,
    val page: Int = 1,
    val total: Int = 0,
    val setlist: List<SfSetlist> = emptyList(),
)

@Serializable
data class SfSetlist(
    val id: String = "",
    val eventDate: String = "",
    val artist: SfArtist = SfArtist(),
    val venue: SfVenue = SfVenue(),
    val tour: SfTour? = null,
    val sets: SfSets = SfSets(),
    val url: String = "",
)

@Serializable
data class SfSets(
    val set: List<SfSet> = emptyList(),
)

@Serializable
data class SfSet(
    val name: String = "",
    val song: List<SfSong> = emptyList(),
)

@Serializable
data class SfSong(
    val name: String = "",
    val tape: Boolean = false,
    val cover: SfArtist? = null,
    val info: String = "",
)

@Serializable
data class SfTour(
    val name: String = "",
)

// ── Artists ──────────────────────────────────────────────────────────

@Serializable
data class SfArtistsResponse(
    val type: String = "",
    val itemsPerPage: Int = 30,
    val page: Int = 1,
    val total: Int = 0,
    val artist: List<SfArtist> = emptyList(),
)

@Serializable
data class SfArtist(
    val mbid: String = "",
    val name: String = "",
    val sortName: String = "",
    val disambiguation: String = "",
    val url: String = "",
)

// ── Cities ──────────────────────────────────────────────────────────

@Serializable
data class SfCitiesResponse(
    val type: String = "",
    val itemsPerPage: Int = 30,
    val page: Int = 1,
    val total: Int = 0,
    val cities: List<SfCity> = emptyList(),
)

// ── Venues ──────────────────────────────────────────────────────────

@Serializable
data class SfVenuesResponse(
    val type: String = "",
    val itemsPerPage: Int = 30,
    val page: Int = 1,
    val total: Int = 0,
    val venue: List<SfVenue> = emptyList(),
)

@Serializable
data class SfVenue(
    val id: String = "",
    val name: String = "",
    val city: SfCity = SfCity(),
    val url: String = "",
)

@Serializable
data class SfCity(
    val id: String = "",
    val name: String = "",
    val state: String = "",
    val stateCode: String = "",
    val coords: SfCoords = SfCoords(),
    val country: SfCountry = SfCountry(),
)

@Serializable
data class SfCoords(
    val lat: Double = 0.0,
    val long: Double = 0.0,
)

@Serializable
data class SfCountry(
    val code: String = "",
    val name: String = "",
)
