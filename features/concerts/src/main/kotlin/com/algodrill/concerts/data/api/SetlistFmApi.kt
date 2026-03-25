package com.algodrill.concerts.data.api

import com.algodrill.concerts.BuildConfig
import com.algodrill.concerts.data.model.SfArtistsResponse
import com.algodrill.concerts.data.model.SfCitiesResponse
import com.algodrill.concerts.data.model.SfSetlistsResponse
import com.algodrill.concerts.data.model.SfVenuesResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SetlistFmApi {

    @GET("1.0/search/setlists")
    suspend fun searchSetlists(
        @Query("cityName") cityName: String? = null,
        @Query("countryCode") countryCode: String? = null,
        @Query("artistMbid") artistMbid: String? = null,
        @Query("artistName") artistName: String? = null,
        @Query("year") year: Int? = null,
        @Query("p") page: Int = 1,
    ): SfSetlistsResponse

    @GET("1.0/artist/{mbid}/setlists")
    suspend fun getArtistSetlists(
        @Path("mbid") mbid: String,
        @Query("p") page: Int = 1,
    ): SfSetlistsResponse

    @GET("1.0/venue/{venueId}/setlists")
    suspend fun getVenueSetlists(
        @Path("venueId") venueId: String,
        @Query("p") page: Int = 1,
    ): SfSetlistsResponse

    @GET("1.0/search/artists")
    suspend fun searchArtists(
        @Query("artistName") artistName: String,
        @Query("p") page: Int = 1,
    ): SfArtistsResponse

    @GET("1.0/search/venues")
    suspend fun searchVenues(
        @Query("name") name: String,
        @Query("p") page: Int = 1,
    ): SfVenuesResponse

    @GET("1.0/search/cities")
    suspend fun searchCities(
        @Query("name") name: String,
        @Query("p") page: Int = 1,
    ): SfCitiesResponse

    companion object {
        const val BASE_URL = "https://api.setlist.fm/rest/"
        const val API_KEY: String = BuildConfig.SETLIST_FM_API_KEY
    }
}
