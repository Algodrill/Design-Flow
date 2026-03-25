package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.repository.ConcertRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchEventsUseCaseTest {

    private val repository: ConcertRepository = mockk()
    private val useCase = SearchEventsUseCase(repository)

    private fun fakeConcert(id: String = "1") = Concert(
        id = id,
        artistName = "Artist",
        date = "1 January 2026",
        datetime = null,
        venue = "Venue",
        city = "Lyon",
        region = "",
        country = "FR",
        imageUrl = null,
        imageLargeUrl = null,
        lineup = listOf("Artist"),
        ticketUrl = null,
    )

    @Test
    fun `invoke delegates to repository with all parameters`() = runTest {
        val expected = listOf(fakeConcert())
        coEvery {
            repository.searchEvents(
                venueCity = "Lyon",
                venueCountry = "FR",
                artistMbid = null,
                venueId = null,
            )
        } returns expected

        val result = useCase(venueCity = "Lyon", venueCountry = "FR")

        assertEquals(expected, result)
        coVerify {
            repository.searchEvents(
                venueCity = "Lyon",
                venueCountry = "FR",
                artistMbid = null,
                venueId = null,
            )
        }
    }

    @Test
    fun `invoke passes artistMbid to repository`() = runTest {
        val expected = listOf(fakeConcert())
        coEvery {
            repository.searchEvents(
                venueCity = null,
                venueCountry = null,
                artistMbid = "mbid-123",
                venueId = null,
            )
        } returns expected

        val result = useCase(artistMbid = "mbid-123")

        assertEquals(expected, result)
    }

    @Test
    fun `invoke passes venueId to repository`() = runTest {
        val expected = listOf(fakeConcert())
        coEvery {
            repository.searchEvents(
                venueCity = null,
                venueCountry = null,
                artistMbid = null,
                venueId = "venue-456",
            )
        } returns expected

        val result = useCase(venueId = "venue-456")

        assertEquals(expected, result)
    }
}
