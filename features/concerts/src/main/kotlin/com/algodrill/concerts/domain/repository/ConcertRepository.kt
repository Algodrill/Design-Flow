package com.algodrill.concerts.domain.repository

import com.algodrill.concerts.domain.model.CitySuggestion
import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.domain.model.SetlistSong

interface ConcertRepository {
    suspend fun searchEvents(
        venueCity: String? = null,
        venueCountry: String? = null,
        artistMbid: String? = null,
        venueId: String? = null,
    ): List<Concert>

    suspend fun searchPerformers(query: String): List<SearchSuggestion.ArtistSuggestion>
    suspend fun searchVenues(query: String): List<SearchSuggestion.VenueSuggestion>
    suspend fun searchCities(query: String): List<CitySuggestion>
    suspend fun getUpcomingArtistEvents(artistName: String): List<Concert>
    suspend fun enrichSetlistWithAlbums(artistName: String, songs: List<SetlistSong>): List<SetlistSong>
}
