package com.algodrill.concerts.domain.usecase

import com.algodrill.concerts.domain.model.Genre
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetGenresUseCaseTest {

    private val useCase = GetGenresUseCase()

    @Test
    fun `invoke returns static genre list`() {
        val genres = useCase()

        assertEquals(Genre.ALL, genres)
        assertTrue(genres.isNotEmpty())
    }

    @Test
    fun `genre list contains expected genres`() {
        val genres = useCase()
        val names = genres.map { it.name }

        assertTrue("Pop" in names)
        assertTrue("Rock" in names)
        assertTrue("Hip-Hop" in names)
        assertTrue("Electronic" in names)
        assertTrue("Jazz" in names)
    }
}
