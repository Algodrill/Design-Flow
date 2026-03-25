package com.algodrill.concerts.data.api

import com.algodrill.concerts.BuildConfig
import com.algodrill.concerts.data.model.BitEvent
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BandsintownApi {

    @GET("artists/{artistName}/events")
    suspend fun getArtistEvents(
        @Path("artistName") artistName: String,
        @Query("app_id") appId: String = APP_ID,
        @Query("date") date: String = "upcoming",
    ): List<BitEvent>

    companion object {
        const val BASE_URL = "https://rest.bandsintown.com/"
        const val APP_ID: String = BuildConfig.BANDSINTOWN_APP_ID
    }
}
