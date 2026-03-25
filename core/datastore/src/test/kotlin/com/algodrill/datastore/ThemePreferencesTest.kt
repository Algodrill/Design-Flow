package com.algodrill.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class ThemePreferencesTest {

    @get:Rule
    val tmpFolder = TemporaryFolder()

    private val testDispatcher = UnconfinedTestDispatcher()
    private val testScope = TestScope(testDispatcher)

    private fun createDataStore(): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            scope = testScope,
            produceFile = { tmpFolder.newFile("theme_prefs.preferences_pb") },
        )

    @Test
    fun `default theme mode is SYSTEM`() = testScope.runTest {
        val prefs = ThemePreferences(createDataStore())

        val mode = prefs.themeMode.first()

        assertEquals(ThemeMode.SYSTEM, mode)
    }

    @Test
    fun `setThemeMode persists DARK`() = testScope.runTest {
        val prefs = ThemePreferences(createDataStore())

        prefs.setThemeMode(ThemeMode.DARK)
        val mode = prefs.themeMode.first()

        assertEquals(ThemeMode.DARK, mode)
    }

    @Test
    fun `setThemeMode persists LIGHT`() = testScope.runTest {
        val prefs = ThemePreferences(createDataStore())

        prefs.setThemeMode(ThemeMode.LIGHT)
        val mode = prefs.themeMode.first()

        assertEquals(ThemeMode.LIGHT, mode)
    }

    @Test
    fun `setThemeMode can switch back to SYSTEM`() = testScope.runTest {
        val prefs = ThemePreferences(createDataStore())

        prefs.setThemeMode(ThemeMode.DARK)
        prefs.setThemeMode(ThemeMode.SYSTEM)
        val mode = prefs.themeMode.first()

        assertEquals(ThemeMode.SYSTEM, mode)
    }
}
