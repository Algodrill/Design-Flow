package com.algodrill.concerts.data.repository

import com.algodrill.concerts.data.api.BandsintownApi
import com.algodrill.concerts.data.api.DeezerApi
import com.algodrill.concerts.data.api.SetlistFmApi
import com.algodrill.concerts.data.model.BitEvent
import com.algodrill.concerts.data.model.SfSetlist
import com.algodrill.concerts.data.model.SfSetlistsResponse
import com.algodrill.concerts.domain.model.CitySuggestion
import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.model.SetlistSong
import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.domain.repository.ConcertRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import android.util.Log
import retrofit2.HttpException
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "ConcertRepository"

@Singleton
class ConcertRepositoryImpl @Inject constructor(
    private val api: SetlistFmApi,
    private val deezerApi: DeezerApi,
    private val bandsintownApi: BandsintownApi,
) : ConcertRepository {

    private data class ArtistCache(
        val imageMedium: String? = null,
        val imageXl: String? = null,
        val genreId: String? = null,
    )

    private val artistCache = ConcurrentHashMap<String, ArtistCache>()

    override suspend fun searchEvents(
        venueCity: String?,
        venueCountry: String?,
        artistMbid: String?,
        venueId: String?,
    ): List<Concert> {
        val setlists = try {
            when {
                artistMbid != null -> {
                    fetchAllSetlistPages { page -> api.searchSetlists(artistMbid = artistMbid, page = page) }
                }
                venueId != null -> {
                    fetchAllSetlistPages { page -> api.getVenueSetlists(venueId = venueId, page = page) }
                }
                else -> {
                    fetchAllSetlistPages { page ->
                        api.searchSetlists(
                            cityName = venueCity,
                            countryCode = venueCountry,
                            page = page,
                        )
                    }
                }
            }
        } catch (_: HttpException) {
            emptyList()
        }

        val concerts = setlists.map { it.toConcert() }
        return enrichWithImages(concerts)
    }

    private suspend fun fetchAllSetlistPages(
        fetch: suspend (page: Int) -> SfSetlistsResponse,
    ): List<SfSetlist> {
        val first = fetch(1)
        val allSetlists = first.setlist.toMutableList()
        val totalPages = ((first.total + first.itemsPerPage - 1) / first.itemsPerPage)
            .coerceAtMost(MAX_PAGES)
        if (totalPages > 1) {
            coroutineScope {
                (2..totalPages).map { page ->
                    async {
                        try { fetch(page).setlist } catch (_: Exception) { emptyList() }
                    }
                }.awaitAll().forEach { allSetlists.addAll(it) }
            }
        }
        return allSetlists
    }

    override suspend fun searchPerformers(
        query: String,
    ): List<SearchSuggestion.ArtistSuggestion> {
        val response = api.searchArtists(artistName = query)
        val queryLower = query.lowercase()
        val sorted = response.artist
            .sortedWith(compareBy { artistRelevanceScore(it.name.lowercase(), queryLower) })
            .distinctBy { it.name.lowercase() }

        val uncached = sorted.map { it.name }.filter { !artistCache.containsKey(it.lowercase()) }
        if (uncached.isNotEmpty()) {
            coroutineScope {
                uncached.map { name -> async { fetchArtistData(name) } }.awaitAll()
            }
        }

        return sorted.map { artist ->
            SearchSuggestion.ArtistSuggestion(
                artistName = artist.name,
                artistMbid = artist.mbid,
                imageUrl = artistCache[artist.name.lowercase()]?.imageMedium,
            )
        }
    }

    private fun artistRelevanceScore(name: String, query: String): Int = when {
        name == query -> 0
        name.startsWith(query) -> 1
        name.split(" ").any { it == query } -> 2
        name.contains(query) -> 3
        else -> 4
    }

    override suspend fun searchVenues(
        query: String,
    ): List<SearchSuggestion.VenueSuggestion> {
        val response = api.searchVenues(name = query)
        val queryLower = query.lowercase()
        return response.venue
            .sortedWith(compareBy { artistRelevanceScore(it.name.lowercase(), queryLower) })
            .map { venue ->
                SearchSuggestion.VenueSuggestion(
                    venueName = venue.name,
                    venueId = venue.id,
                    city = venue.city.name,
                    lat = venue.city.coords.lat,
                    lng = venue.city.coords.long,
                )
            }
    }

    override suspend fun searchCities(query: String): List<CitySuggestion> {
        val response = try {
            api.searchCities(name = query)
        } catch (_: Exception) {
            return emptyList()
        }
        val queryLower = query.lowercase()
        return response.cities
            .map { city ->
                CitySuggestion(
                    cityName = city.name,
                    state = city.state,
                    countryCode = city.country.code.uppercase(),
                    countryName = city.country.name,
                )
            }
            .distinctBy { "${it.cityName},${it.countryCode}" }
            .sortedWith(
                compareBy<CitySuggestion> { artistRelevanceScore(it.cityName.lowercase(), queryLower) }
                    .thenBy { COUNTRY_PRIORITY[it.countryCode] ?: Int.MAX_VALUE },
            )
            .take(10)
    }

    override suspend fun enrichSetlistWithAlbums(
        artistName: String,
        songs: List<SetlistSong>,
    ): List<SetlistSong> = coroutineScope {
        songs.map { song ->
            async {
                if (song.isTape || song.coverArtist != null) return@async song
                try {
                    val query = "artist:\"$artistName\" track:\"${song.name}\""
                    val response = deezerApi.searchTrack(query = query, limit = 1)
                    val albumTitle = response.data.firstOrNull()?.album?.title
                    song.copy(albumName = albumTitle)
                } catch (_: Exception) {
                    song
                }
            }
        }.awaitAll()
    }

    override suspend fun getUpcomingArtistEvents(artistName: String): List<Concert> {
        return try {
            val events = bandsintownApi.getArtistEvents(artistName = artistName)
            val concerts = events.map { it.toConcert() }
            enrichWithImages(concerts)
        } catch (_: Exception) {
            emptyList()
        }
    }

    private suspend fun enrichWithImages(concerts: List<Concert>): List<Concert> {
        val uniqueNames = concerts.map { it.artistName }.distinct()
        val uncached = uniqueNames.filter { !artistCache.containsKey(it.lowercase()) }

        if (uncached.isNotEmpty()) {
            coroutineScope {
                uncached.map { name ->
                    async { fetchArtistData(name) }
                }.awaitAll()
            }
        }

        return concerts.map { concert ->
            val cache = artistCache[concert.artistName.lowercase()]
            concert.copy(
                imageUrl = cache?.imageMedium,
                imageLargeUrl = cache?.imageXl,
                genreId = cache?.genreId,
            )
        }
    }

    private suspend fun fetchArtistData(name: String) {
        val key = name.lowercase()
        if (artistCache.containsKey(key)) return
        try {
            val response = deezerApi.searchArtist(query = name, limit = 1)
            val artist = response.data.firstOrNull()
            if (artist != null) {
                val genreId = try {
                    val albums = deezerApi.getArtistAlbums(artist.id, limit = 1)
                    albums.data.firstOrNull()?.genreId?.let { DEEZER_GENRE_MAP[it] }
                } catch (_: Exception) { null }
                artistCache[key] = ArtistCache(
                    imageMedium = artist.pictureMedium.ifBlank { null },
                    imageXl = artist.pictureXl.ifBlank { null },
                    genreId = genreId,
                )
            } else {
                Log.w(TAG, "Deezer: no artist found for \"$name\"")
                artistCache[key] = ArtistCache()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Deezer image fetch failed for \"$name\"", e)
            artistCache[key] = ArtistCache()
        }
    }

    private fun BitEvent.toConcert(): Concert {
        val parsedDate = parseBitDatetime(datetime)
        return Concert(
            id = "bit_$id",
            artistName = artist.name,
            date = formatDate(parsedDate),
            datetime = parsedDate,
            venue = venue.name,
            city = venue.city,
            region = venue.region,
            country = venue.country,
            imageUrl = artist.thumbUrl.ifBlank { null },
            imageLargeUrl = artist.imageUrl.ifBlank { null },
            lineup = lineup,
            ticketUrl = offers.firstOrNull { it.status == "available" }?.url,
        )
    }

    private fun SfSetlist.toConcert(): Concert {
        val parsedDate = parseEventDate(eventDate)
        val songs = sets.set.flatMap { set ->
            set.song.map { song ->
                SetlistSong(
                    name = song.name,
                    isTape = song.tape,
                    coverArtist = song.cover?.name,
                    info = song.info,
                )
            }
        }
        return Concert(
            id = id,
            artistName = artist.name,
            date = formatDate(parsedDate),
            datetime = parsedDate,
            venue = venue.name,
            city = venue.city.name,
            region = venue.city.state,
            country = venue.city.country.name,
            imageUrl = null,
            imageLargeUrl = null,
            lineup = listOf(artist.name),
            ticketUrl = url.ifBlank { null },
            setlist = songs,
        )
    }

    companion object {
        private const val MAX_PAGES = 10

        private val COUNTRY_PRIORITY = mapOf(
            "FR" to 0, "BE" to 1, "CH" to 2, "CA" to 3,
            "GB" to 4, "DE" to 5, "ES" to 6, "IT" to 7,
            "US" to 8, "PT" to 9, "NL" to 10, "AT" to 11,
        )

        private val DEEZER_GENRE_MAP = mapOf(
            1 to "pop",
            2 to "hip-hop",
            3 to "rock",
            4 to "electronic",
            5 to "rnb",
            6 to "rock",
            7 to "electronic",
            8 to "folk",
            9 to "reggae",
            10 to "jazz",
            11 to "classical",
            13 to "metal",
            14 to "rnb",
            17 to "blues",
            18 to "latin",
            20 to "latin",
            22 to "country",
            152 to "metal",
            464 to "metal",
        )

        private val apiDateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        private val bitDatetimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
        private val displayFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.FRANCE)

        private fun parseBitDatetime(raw: String): LocalDate? {
            if (raw.isBlank()) return null
            return try {
                LocalDate.parse(raw, bitDatetimeFormatter)
            } catch (_: Exception) {
                null
            }
        }

        private fun parseEventDate(raw: String): LocalDate? {
            if (raw.isBlank()) return null
            return try {
                LocalDate.parse(raw, apiDateFormatter)
            } catch (_: Exception) {
                null
            }
        }

        private fun formatDate(date: LocalDate?): String {
            if (date == null) return ""
            return try {
                date.format(displayFormatter)
            } catch (_: Exception) {
                date.toString()
            }
        }
    }
}
