package com.algodrill.concerts.ui

import com.algodrill.concerts.data.FilterPreferences
import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.model.Genre
import com.algodrill.concerts.domain.model.LocationFilter
import com.algodrill.concerts.domain.model.SetlistSong
import com.algodrill.concerts.domain.usecase.EnrichSetlistWithAlbumsUseCase
import com.algodrill.concerts.domain.usecase.GetGenresUseCase
import com.algodrill.concerts.domain.usecase.GetUpcomingArtistEventsUseCase
import com.algodrill.concerts.domain.usecase.SearchArtistsUseCase
import com.algodrill.concerts.domain.usecase.SearchCitiesUseCase
import com.algodrill.concerts.domain.usecase.SearchEventsUseCase
import com.algodrill.concerts.domain.usecase.SearchVenuesUseCase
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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.time.LocalDate

@OptIn(ExperimentalCoroutinesApi::class)
class ConcertViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val getGenresUseCase: GetGenresUseCase = mockk()
    private val searchEventsUseCase: SearchEventsUseCase = mockk()
    private val searchArtistsUseCase: SearchArtistsUseCase = mockk()
    private val searchVenuesUseCase: SearchVenuesUseCase = mockk()
    private val searchCitiesUseCase: SearchCitiesUseCase = mockk()
    private val getUpcomingArtistEventsUseCase: GetUpcomingArtistEventsUseCase = mockk()
    private val enrichSetlistWithAlbumsUseCase: EnrichSetlistWithAlbumsUseCase = mockk()
    private val filterPreferences: FilterPreferences = mockk()

    private fun fakeConcert(
        id: String = "1",
        artistName: String = "Daft Punk",
        genreId: String? = null,
    ) = Concert(
        id = id,
        artistName = artistName,
        date = "15 March 2026",
        datetime = LocalDate.of(2026, 3, 15),
        venue = "Stade de France",
        city = "Paris",
        region = "Ile-de-France",
        country = "France",
        imageUrl = null,
        imageLargeUrl = null,
        lineup = listOf(artistName),
        ticketUrl = null,
        genreId = genreId,
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { getGenresUseCase() } returns Genre.ALL
        every { filterPreferences.locationFilter } returns flowOf(LocationFilter())
        every { filterPreferences.selectedGenre } returns flowOf(null)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel(): ConcertViewModel {
        return ConcertViewModel(
            getGenresUseCase = getGenresUseCase,
            searchEventsUseCase = searchEventsUseCase,
            searchArtistsUseCase = searchArtistsUseCase,
            searchVenuesUseCase = searchVenuesUseCase,
            searchCitiesUseCase = searchCitiesUseCase,
            getUpcomingArtistEventsUseCase = getUpcomingArtistEventsUseCase,
            enrichSetlistWithAlbumsUseCase = enrichSetlistWithAlbumsUseCase,
            filterPreferences = filterPreferences,
        )
    }

    @Test
    fun `init loads concerts into Success state`() = runTest {
        val concerts = listOf(fakeConcert())
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns concerts

        val viewModel = createViewModel()

        val state = viewModel.uiState.value
        assertTrue(state is ConcertUiState.Success)
        assertEquals(concerts, (state as ConcertUiState.Success).concerts)
    }

    @Test
    fun `init handles error`() = runTest {
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } throws RuntimeException("Network error")

        val viewModel = createViewModel()

        val state = viewModel.uiState.value
        assertTrue(state is ConcertUiState.Error)
        assertEquals("Network error", (state as ConcertUiState.Error).message)
    }

    @Test
    fun `onGenreSelected filters concerts`() = runTest {
        val rockConcert = fakeConcert(id = "1", artistName = "Rock Band", genreId = "rock")
        val popConcert = fakeConcert(id = "2", artistName = "Pop Star", genreId = "pop")
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns listOf(rockConcert, popConcert)
        coEvery { filterPreferences.setSelectedGenre(any()) } returns Unit

        val viewModel = createViewModel()
        val rockGenre = Genre("rock", "Rock")
        viewModel.onGenreSelected(rockGenre)

        val state = viewModel.uiState.value as ConcertUiState.Success
        assertEquals(1, state.concerts.size)
        assertEquals("Rock Band", state.concerts.first().artistName)
        assertEquals(rockGenre, state.selectedGenre)
        assertFalse(state.isGenreExpanded)
    }

    @Test
    fun `onGenreSelected with null clears filter`() = runTest {
        val concerts = listOf(
            fakeConcert(id = "1", genreId = "rock"),
            fakeConcert(id = "2", genreId = "pop"),
        )
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns concerts
        coEvery { filterPreferences.setSelectedGenre(any()) } returns Unit

        val viewModel = createViewModel()
        viewModel.onGenreSelected(Genre("rock", "Rock"))
        viewModel.onGenreSelected(null)

        val state = viewModel.uiState.value as ConcertUiState.Success
        assertEquals(2, state.concerts.size)
    }

    @Test
    fun `onSearchQueryChanged updates query in state`() = runTest {
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns emptyList()

        val viewModel = createViewModel()
        viewModel.onSearchQueryChanged("Daft")

        val state = viewModel.uiState.value as ConcertUiState.Success
        assertEquals("Daft", state.searchQuery)
    }

    @Test
    fun `onSearchQueryChanged with blank clears suggestions`() = runTest {
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns emptyList()

        val viewModel = createViewModel()
        viewModel.onSearchQueryChanged("Daft")
        viewModel.onSearchQueryChanged("")

        val state = viewModel.uiState.value as ConcertUiState.Success
        assertEquals("", state.searchQuery)
        assertTrue(state.searchSuggestions.isEmpty())
        assertFalse(state.isSearchDropdownVisible)
    }

    @Test
    fun `onToggleLocationExpanded toggles state`() = runTest {
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns emptyList()

        val viewModel = createViewModel()

        viewModel.onToggleLocationExpanded()
        assertTrue((viewModel.uiState.value as ConcertUiState.Success).isLocationExpanded)

        viewModel.onToggleLocationExpanded()
        assertFalse((viewModel.uiState.value as ConcertUiState.Success).isLocationExpanded)
    }

    @Test
    fun `onToggleGenreExpanded toggles state`() = runTest {
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns emptyList()

        val viewModel = createViewModel()

        viewModel.onToggleGenreExpanded()
        assertTrue((viewModel.uiState.value as ConcertUiState.Success).isGenreExpanded)

        viewModel.onToggleGenreExpanded()
        assertFalse((viewModel.uiState.value as ConcertUiState.Success).isGenreExpanded)
    }

    @Test
    fun `onClearLocation clears location query`() = runTest {
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns emptyList()

        val viewModel = createViewModel()
        viewModel.onLocationQueryChanged("Par")
        viewModel.onClearLocation()

        val state = viewModel.uiState.value as ConcertUiState.Success
        assertEquals("", state.locationQuery)
        assertTrue(state.citySuggestions.isEmpty())
    }

    @Test
    fun `onNavigateToArtistDetail sets detail loading state`() = runTest {
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns emptyList()
        coEvery { getUpcomingArtistEventsUseCase("Justice") } returns emptyList()
        coEvery { searchEventsUseCase(artistMbid = "mbid-1") } returns emptyList()

        val viewModel = createViewModel()
        viewModel.onNavigateToArtistDetail("mbid-1", "Justice", "http://img.jpg")

        val state = viewModel.uiState.value as ConcertUiState.Success
        assertEquals("Justice", state.selectedArtistName)
        assertEquals("http://img.jpg", state.selectedArtistImageUrl)
    }

    @Test
    fun `loadAlbumDistribution enriches setlist and computes distribution`() = runTest {
        val concert = fakeConcert().copy(
            setlist = listOf(
                SetlistSong(name = "Around the World"),
                SetlistSong(name = "Da Funk"),
            ),
        )
        coEvery { searchEventsUseCase(venueCity = "Lyon", venueCountry = "FR") } returns listOf(concert)
        coEvery {
            enrichSetlistWithAlbumsUseCase("Daft Punk", any())
        } returns listOf(
            SetlistSong(name = "Around the World", albumName = "Homework"),
            SetlistSong(name = "Da Funk", albumName = "Homework"),
        )

        val viewModel = createViewModel()
        viewModel.loadAlbumDistribution("1")

        val state = viewModel.uiState.value as ConcertUiState.Success
        assertEquals(mapOf("Homework" to 2), state.albumDistribution)
        assertFalse(state.isAlbumDistributionLoading)
    }
}
