package com.algodrill.concerts.data.repository

import com.algodrill.concerts.data.api.BandsintownApi
import com.algodrill.concerts.data.api.DeezerApi
import com.algodrill.concerts.data.api.SetlistFmApi
import com.algodrill.concerts.data.model.BitArtist
import com.algodrill.concerts.data.model.BitEvent
import com.algodrill.concerts.data.model.BitVenue
import com.algodrill.concerts.data.model.DzArtist
import com.algodrill.concerts.data.model.DzArtistSearchResponse
import com.algodrill.concerts.data.model.DzTrack
import com.algodrill.concerts.data.model.DzTrackAlbum
import com.algodrill.concerts.data.model.DzTrackSearchResponse
import com.algodrill.concerts.data.model.SfArtist
import com.algodrill.concerts.data.model.SfArtistsResponse
import com.algodrill.concerts.data.model.SfCitiesResponse
import com.algodrill.concerts.data.model.SfCity
import com.algodrill.concerts.data.model.SfCoords
import com.algodrill.concerts.data.model.SfCountry
import com.algodrill.concerts.data.model.SfSetlist
import com.algodrill.concerts.data.model.SfSetlistsResponse
import com.algodrill.concerts.data.model.SfSets
import com.algodrill.concerts.data.model.SfVenue
import com.algodrill.concerts.data.model.SfVenuesResponse
import com.algodrill.concerts.domain.model.SetlistSong
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ConcertRepositoryImplTest {

    private val api: SetlistFmApi = mockk()
    private val deezerApi: DeezerApi = mockk()
    private val bandsintownApi: BandsintownApi = mockk()
    private val repository = ConcertRepositoryImpl(api, deezerApi, bandsintownApi)

    private fun sfSetlist(
        id: String = "1",
        artistName: String = "Daft Punk",
        eventDate: String = "15-03-2026",
    ) = SfSetlist(
        id = id,
        artist = SfArtist(name = artistName, mbid = "mbid-1"),
        eventDate = eventDate,
        venue = SfVenue(
            id = "v1",
            name = "Stade de France",
            city = SfCity(
                name = "Paris",
                state = "Ile-de-France",
                country = SfCountry(code = "FR", name = "France"),
                coords = SfCoords(lat = 48.9, long = 2.36),
            ),
        ),
        sets = SfSets(set = emptyList()),
        url = "",
    )

    @Test
    fun `searchEvents by city returns concerts`() = runTest {
        coEvery {
            api.searchSetlists(cityName = "Lyon", countryCode = "FR", page = any())
        } returns SfSetlistsResponse(setlist = listOf(sfSetlist()), total = 1)
        coEvery { deezerApi.searchArtist(any(), any()) } returns DzArtistSearchResponse(data = emptyList())

        val result = repository.searchEvents(venueCity = "Lyon", venueCountry = "FR")

        assertTrue(result.isNotEmpty())
        assertEquals("Daft Punk", result.first().artistName)
    }

    @Test
    fun `searchEvents by artistMbid calls correct API`() = runTest {
        coEvery {
            api.searchSetlists(artistMbid = "mbid-1", page = any())
        } returns SfSetlistsResponse(setlist = listOf(sfSetlist()), total = 1)
        coEvery { deezerApi.searchArtist(any(), any()) } returns DzArtistSearchResponse(data = emptyList())

        val result = repository.searchEvents(artistMbid = "mbid-1")

        assertTrue(result.isNotEmpty())
    }

    @Test
    fun `searchEvents by venueId calls venue setlists`() = runTest {
        coEvery {
            api.getVenueSetlists(venueId = "v1", page = any())
        } returns SfSetlistsResponse(setlist = listOf(sfSetlist()), total = 1)
        coEvery { deezerApi.searchArtist(any(), any()) } returns DzArtistSearchResponse(data = emptyList())

        val result = repository.searchEvents(venueId = "v1")

        assertTrue(result.isNotEmpty())
    }

    @Test
    fun `searchPerformers returns sorted artists`() = runTest {
        coEvery { api.searchArtists(artistName = "Daft") } returns SfArtistsResponse(
            artist = listOf(
                SfArtist(name = "Daft Punk", mbid = "mbid-1"),
                SfArtist(name = "Daft", mbid = "mbid-2"),
            ),
        )

        val result = repository.searchPerformers("Daft")

        assertEquals(2, result.size)
        assertEquals("Daft", result.first().artistName)
    }

    @Test
    fun `searchVenues returns venue suggestions`() = runTest {
        coEvery { api.searchVenues(name = "Olympia") } returns SfVenuesResponse(
            venue = listOf(
                SfVenue(
                    id = "v1",
                    name = "Olympia",
                    city = SfCity(
                        name = "Paris",
                        state = "",
                        country = SfCountry(code = "FR", name = "France"),
                        coords = SfCoords(lat = 48.87, long = 2.33),
                    ),
                ),
            ),
        )

        val result = repository.searchVenues("Olympia")

        assertEquals(1, result.size)
        assertEquals("Olympia", result.first().venueName)
        assertEquals("Paris", result.first().city)
    }

    @Test
    fun `searchCities deduplicates results`() = runTest {
        coEvery { api.searchCities(name = "Lyon") } returns SfCitiesResponse(
            cities = listOf(
                SfCity(name = "Lyon", state = "ARA", country = SfCountry(code = "FR", name = "France")),
                SfCity(name = "Lyon", state = "Different", country = SfCountry(code = "FR", name = "France")),
            ),
        )

        val result = repository.searchCities("Lyon")

        assertEquals(1, result.size)
        assertEquals("Lyon", result.first().cityName)
    }

    @Test
    fun `enrichSetlistWithAlbums enriches songs via Deezer`() = runTest {
        val songs = listOf(SetlistSong(name = "Around the World"))
        coEvery {
            deezerApi.searchTrack(query = any(), limit = 1)
        } returns DzTrackSearchResponse(
            data = listOf(DzTrack(album = DzTrackAlbum(title = "Homework"))),
        )

        val result = repository.enrichSetlistWithAlbums("Daft Punk", songs)

        assertEquals("Homework", result.first().albumName)
    }

    @Test
    fun `enrichSetlistWithAlbums skips tape songs`() = runTest {
        val songs = listOf(SetlistSong(name = "Tape", isTape = true))

        val result = repository.enrichSetlistWithAlbums("Daft Punk", songs)

        assertEquals(true, result.first().isTape)
    }

    @Test
    fun `getUpcomingArtistEvents returns concerts from bandsintown`() = runTest {
        coEvery { bandsintownApi.getArtistEvents(artistName = "Justice") } returns listOf(
            BitEvent(
                id = "bit-1",
                artist = BitArtist(name = "Justice", thumbUrl = "", imageUrl = ""),
                venue = BitVenue(name = "Zenith", city = "Paris", region = "", country = "France"),
                datetime = "2026-03-15T20:00:00",
                lineup = listOf("Justice"),
                offers = emptyList(),
            ),
        )
        coEvery { deezerApi.searchArtist(any(), any()) } returns DzArtistSearchResponse(data = emptyList())

        val result = repository.getUpcomingArtistEvents("Justice")

        assertTrue(result.isNotEmpty())
        assertEquals("Justice", result.first().artistName)
    }

    @Test
    fun `getUpcomingArtistEvents returns empty on error`() = runTest {
        coEvery { bandsintownApi.getArtistEvents(artistName = "Unknown") } throws RuntimeException("404")

        val result = repository.getUpcomingArtistEvents("Unknown")

        assertTrue(result.isEmpty())
    }
}
