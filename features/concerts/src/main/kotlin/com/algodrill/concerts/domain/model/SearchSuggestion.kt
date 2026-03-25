package com.algodrill.concerts.domain.model

sealed class SearchSuggestion(val displayName: String) {
    data class ArtistSuggestion(
        val artistName: String,
        val artistMbid: String,
        val imageUrl: String? = null,
    ) : SearchSuggestion(artistName)

    data class VenueSuggestion(
        val venueName: String,
        val venueId: String,
        val city: String,
        val lat: Double = 0.0,
        val lng: Double = 0.0,
    ) : SearchSuggestion("$venueName, $city")

    data class EventSuggestion(
        val eventTitle: String,
        val eventId: String,
        val imageUrl: String? = null,
    ) : SearchSuggestion(eventTitle)
}
