package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.domain.repository.ConcertRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchArtistsUseCaseTest {

    private val repository: ConcertRepository = mockk()
    private val useCase = SearchArtistsUseCase(repository)

    @Test
    fun `invoke delegates to repository searchPerformers`() = runTest {
        val expected = listOf(
            SearchSuggestion.ArtistSuggestion("Daft Punk", "mbid-1", "http://img.jpg"),
        )
        coEvery { repository.searchPerformers("Daft") } returns expected

        val result = useCase("Daft")

        assertEquals(expected, result)
        coVerify { repository.searchPerformers("Daft") }
    }
}
