package com.algodrill.showsflow.settings

import com.algodrill.datastore.ThemeMode
import com.algodrill.datastore.ThemePreferences
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private val themePreferences: ThemePreferences = mockk()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init loads default theme mode SYSTEM`() = runTest {
        every { themePreferences.themeMode } returns flowOf(ThemeMode.SYSTEM)

        val viewModel = SettingsViewModel(themePreferences)

        assertEquals(ThemeMode.SYSTEM, viewModel.themeMode.value)
    }

    @Test
    fun `onThemeModeChanged calls preferences`() = runTest {
        every { themePreferences.themeMode } returns flowOf(ThemeMode.SYSTEM)
        coEvery { themePreferences.setThemeMode(any()) } returns Unit

        val viewModel = SettingsViewModel(themePreferences)
        viewModel.onThemeModeChanged(ThemeMode.LIGHT)

        coVerify { themePreferences.setThemeMode(ThemeMode.LIGHT) }
    }
}
