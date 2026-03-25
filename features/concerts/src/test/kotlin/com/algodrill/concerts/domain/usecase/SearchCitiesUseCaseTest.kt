package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.CitySuggestion
import com.algodrill.concerts.domain.repository.ConcertRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchCitiesUseCaseTest {

    private val repository: ConcertRepository = mockk()
    private val useCase = SearchCitiesUseCase(repository)

    @Test
    fun `invoke delegates to repository searchCities`() = runTest {
        val expected = listOf(
            CitySuggestion("Lyon", "Auvergne-Rhone-Alpes", "FR", "France"),
        )
        coEvery { repository.searchCities("Lyon") } returns expected

        val result = useCase("Lyon")

        assertEquals(expected, result)
        coVerify { repository.searchCities("Lyon") }
    }
}
