package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.SetlistSong
import com.algodrill.concerts.domain.repository.ConcertRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class EnrichSetlistWithAlbumsUseCaseTest {

    private val repository: ConcertRepository = mockk()
    private val useCase = EnrichSetlistWithAlbumsUseCase(repository)

    @Test
    fun `invoke delegates to repository enrichSetlistWithAlbums`() = runTest {
        val songs = listOf(
            SetlistSong(name = "Around the World"),
            SetlistSong(name = "Da Funk"),
        )
        val enriched = listOf(
            SetlistSong(name = "Around the World", albumName = "Homework"),
            SetlistSong(name = "Da Funk", albumName = "Homework"),
        )
        coEvery { repository.enrichSetlistWithAlbums("Daft Punk", songs) } returns enriched

        val result = useCase("Daft Punk", songs)

        assertEquals(enriched, result)
        coVerify { repository.enrichSetlistWithAlbums("Daft Punk", songs) }
    }
}
