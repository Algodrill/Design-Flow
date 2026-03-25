package com.algodrill.concerts.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ConcertTest {

    @Test
    fun `Concert default values`() {
        val concert = Concert(
            id = "1",
            artistName = "Daft Punk",
            date = "15 March 2026",
            datetime = LocalDate.of(2026, 3, 15),
            venue = "Stade de France",
            city = "Paris",
            region = "Ile-de-France",
            country = "France",
            imageUrl = null,
            imageLargeUrl = null,
            lineup = listOf("Daft Punk"),
            ticketUrl = null,
        )
        assertTrue(concert.setlist.isEmpty())
        assertNull(concert.genreId)
    }

    @Test
    fun `Concert equality`() {
        val concert1 = Concert(
            id = "1", artistName = "A", date = "", datetime = null,
            venue = "V", city = "C", region = "", country = "",
            imageUrl = null, imageLargeUrl = null, lineup = emptyList(), ticketUrl = null,
        )
        val concert2 = concert1.copy()
        assertEquals(concert1, concert2)
    }

    @Test
    fun `Concert inequality on different id`() {
        val concert1 = Concert(
            id = "1", artistName = "A", date = "", datetime = null,
            venue = "V", city = "C", region = "", country = "",
            imageUrl = null, imageLargeUrl = null, lineup = emptyList(), ticketUrl = null,
        )
        val concert2 = concert1.copy(id = "2")
        assertNotEquals(concert1, concert2)
    }

    @Test
    fun `SetlistSong default values`() {
        val song = SetlistSong(name = "Song")
        assertEquals(false, song.isTape)
        assertNull(song.coverArtist)
        assertEquals("", song.info)
        assertNull(song.albumName)
    }

    @Test
    fun `Genre equality`() {
        val genre1 = Genre("rock", "Rock")
        val genre2 = Genre("rock", "Rock")
        assertEquals(genre1, genre2)
    }

    @Test
    fun `Genre ALL is not empty`() {
        assertTrue(Genre.ALL.isNotEmpty())
    }

    @Test
    fun `LocationFilter default values`() {
        val filter = LocationFilter()
        assertEquals("Lyon", filter.city)
        assertEquals("FR", filter.country)
        assertEquals("Lyon, France", filter.displayName)
    }

    @Test
    fun `CitySuggestion displayName format`() {
        val suggestion = CitySuggestion("Paris", "Ile-de-France", "FR", "France")
        assertEquals("Paris, France", suggestion.displayName)
    }

}
