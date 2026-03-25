package com.algodrill.concerts.data.api

import com.algodrill.concerts.data.model.DzAlbumListResponse
import com.algodrill.concerts.data.model.DzArtistSearchResponse
import com.algodrill.concerts.data.model.DzTrackSearchResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DeezerApi {

    @GET("search/artist")
    suspend fun searchArtist(
        @Query("q") query: String,
        @Query("limit") limit: Int = 1,
    ): DzArtistSearchResponse

    @GET("artist/{id}/albums")
    suspend fun getArtistAlbums(
        @Path("id") artistId: Long,
        @Query("limit") limit: Int = 1,
    ): DzAlbumListResponse

    @GET("search/track")
    suspend fun searchTrack(
        @Query("q") query: String,
        @Query("limit") limit: Int = 1,
    ): DzTrackSearchResponse

    companion object {
        const val BASE_URL = "https://api.deezer.com/"
    }
}
