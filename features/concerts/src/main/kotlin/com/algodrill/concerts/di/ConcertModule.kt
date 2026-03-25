package com.algodrill.concerts.di

import com.algodrill.concerts.data.api.BandsintownApi
import com.algodrill.concerts.data.api.DeezerApi
import com.algodrill.concerts.data.api.SetlistFmApi
import com.algodrill.concerts.data.repository.ConcertRepositoryImpl
import com.algodrill.concerts.domain.repository.ConcertRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ConcertModule {

    @Provides
    @Singleton
    fun provideJson(): Json = Json { ignoreUnknownKeys = true }

    @Provides
    @Singleton
    fun provideSetlistFmApi(json: Json): SetlistFmApi {
        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("x-api-key", SetlistFmApi.API_KEY)
                    .addHeader("Accept", "application/json")
                    .build()
                chain.proceed(request)
            }
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BASIC
                },
            )
            .build()

        return Retrofit.Builder()
            .baseUrl(SetlistFmApi.BASE_URL)
            .client(client)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(SetlistFmApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDeezerApi(json: Json): DeezerApi =
        Retrofit.Builder()
            .baseUrl(DeezerApi.BASE_URL)
            .client(OkHttpClient.Builder().build())
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(DeezerApi::class.java)

    @Provides
    @Singleton
    fun provideBandsintownApi(json: Json): BandsintownApi =
        Retrofit.Builder()
            .baseUrl(BandsintownApi.BASE_URL)
            .client(OkHttpClient.Builder().build())
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(BandsintownApi::class.java)

}

@Module
@InstallIn(SingletonComponent::class)
abstract class ConcertBindsModule {

    @Binds
    @Singleton
    abstract fun bindConcertRepository(impl: ConcertRepositoryImpl): ConcertRepository
}
