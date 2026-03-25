package com.algodrill.concerts.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import com.algodrill.concerts.domain.model.Genre
import com.algodrill.concerts.domain.model.LocationFilter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class FilterPreferencesTest {

    @get:Rule
    val tmpFolder = TemporaryFolder()

    private val testDispatcher = UnconfinedTestDispatcher()
    private val testScope = TestScope(testDispatcher)

    private fun createDataStore(): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            scope = testScope,
            produceFile = { tmpFolder.newFile("test_prefs.preferences_pb") },
        )

    @Test
    fun `default locationFilter is Lyon FR`() = testScope.runTest {
        val prefs = FilterPreferences(createDataStore())

        val filter = prefs.locationFilter.first()

        assertEquals("Lyon", filter.city)
        assertEquals("FR", filter.country)
        assertEquals("Lyon, France", filter.displayName)
    }

    @Test
    fun `setLocationFilter persists value`() = testScope.runTest {
        val prefs = FilterPreferences(createDataStore())
        val newFilter = LocationFilter("Paris", "FR", "Paris, France")

        prefs.setLocationFilter(newFilter)
        val result = prefs.locationFilter.first()

        assertEquals(newFilter, result)
    }

    @Test
    fun `default selectedGenre is null`() = testScope.runTest {
        val prefs = FilterPreferences(createDataStore())

        val genre = prefs.selectedGenre.first()

        assertNull(genre)
    }

    @Test
    fun `setSelectedGenre persists genre`() = testScope.runTest {
        val prefs = FilterPreferences(createDataStore())
        val genre = Genre("rock", "Rock")

        prefs.setSelectedGenre(genre)
        val result = prefs.selectedGenre.first()

        assertEquals(genre, result)
    }

    @Test
    fun `setSelectedGenre null removes genre`() = testScope.runTest {
        val prefs = FilterPreferences(createDataStore())

        prefs.setSelectedGenre(Genre("rock", "Rock"))
        prefs.setSelectedGenre(null)
        val result = prefs.selectedGenre.first()

        assertNull(result)
    }
}
