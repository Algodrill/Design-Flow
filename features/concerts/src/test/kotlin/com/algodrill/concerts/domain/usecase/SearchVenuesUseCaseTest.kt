package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.domain.repository.ConcertRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchVenuesUseCaseTest {

    private val repository: ConcertRepository = mockk()
    private val useCase = SearchVenuesUseCase(repository)

    @Test
    fun `invoke delegates to repository searchVenues`() = runTest {
        val expected = listOf(
            SearchSuggestion.VenueSuggestion("Olympia", "v-1", "Paris", 48.87, 2.33),
        )
        coEvery { repository.searchVenues("Olympia") } returns expected

        val result = useCase("Olympia")

        assertEquals(expected, result)
        coVerify { repository.searchVenues("Olympia") }
    }
}
