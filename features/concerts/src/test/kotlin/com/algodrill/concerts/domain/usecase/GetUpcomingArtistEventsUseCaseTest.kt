package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.repository.ConcertRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class GetUpcomingArtistEventsUseCaseTest {

    private val repository: ConcertRepository = mockk()
    private val useCase = GetUpcomingArtistEventsUseCase(repository)

    @Test
    fun `invoke delegates to repository getUpcomingArtistEvents`() = runTest {
        val expected = listOf(
            Concert(
                id = "1",
                artistName = "Justice",
                date = "15 March 2026",
                datetime = LocalDate.of(2026, 3, 15),
                venue = "Zenith",
                city = "Paris",
                region = "",
                country = "France",
                imageUrl = null,
                imageLargeUrl = null,
                lineup = listOf("Justice"),
                ticketUrl = null,
            ),
        )
        coEvery { repository.getUpcomingArtistEvents("Justice") } returns expected

        val result = useCase("Justice")

        assertEquals(expected, result)
        coVerify { repository.getUpcomingArtistEvents("Justice") }
    }
}
