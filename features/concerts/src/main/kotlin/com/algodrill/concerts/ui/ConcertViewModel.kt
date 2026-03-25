package com.algodrill.concerts.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.algodrill.concerts.data.FilterPreferences
import com.algodrill.concerts.domain.model.CitySuggestion
import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.model.Genre
import com.algodrill.concerts.domain.model.LocationFilter
import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.domain.usecase.EnrichSetlistWithAlbumsUseCase
import com.algodrill.concerts.domain.usecase.GetGenresUseCase
import com.algodrill.concerts.domain.usecase.GetUpcomingArtistEventsUseCase
import com.algodrill.concerts.domain.usecase.SearchArtistsUseCase
import com.algodrill.concerts.domain.usecase.SearchCitiesUseCase
import com.algodrill.concerts.domain.usecase.SearchEventsUseCase
import com.algodrill.concerts.domain.usecase.SearchVenuesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

sealed interface ConcertUiState {
    data object Loading : ConcertUiState
    data class Success(
        val concerts: List<Concert>,
        val allConcerts: List<Concert>,
        val genres: List<Genre>,
        val selectedGenre: Genre?,
        val searchQuery: String,
        val searchSuggestions: List<SearchSuggestion>,
        val isSearchDropdownVisible: Boolean,
        val isLoadingEvents: Boolean,
        val locationFilter: LocationFilter,
        val locationQuery: String,
        val citySuggestions: List<CitySuggestion>,
        val isCityDropdownVisible: Boolean,
        val isLocationExpanded: Boolean,
        val isGenreExpanded: Boolean = false,
        val activeArtistMbid: String? = null,
        val activeVenueId: String? = null,
        val allArtistSuggestions: List<SearchSuggestion.ArtistSuggestion> = emptyList(),
        val allVenueSuggestions: List<SearchSuggestion.VenueSuggestion> = emptyList(),
        val allEventSuggestions: List<SearchSuggestion.EventSuggestion> = emptyList(),
        val detailConcerts: List<Concert> = emptyList(),
        val detailPastConcerts: List<Concert> = emptyList(),
        val isDetailLoading: Boolean = false,
        val selectedArtistName: String? = null,
        val selectedArtistImageUrl: String? = null,
        val selectedVenueName: String? = null,
        val selectedVenueCity: String? = null,
        val selectedVenueLat: Double = 0.0,
        val selectedVenueLng: Double = 0.0,
        val albumDistribution: Map<String, Int> = emptyMap(),
        val isAlbumDistributionLoading: Boolean = false,
    ) : ConcertUiState
    data class Error(val message: String) : ConcertUiState
}

@OptIn(FlowPreview::class)
@HiltViewModel
class ConcertViewModel @Inject constructor(
    private val getGenresUseCase: GetGenresUseCase,
    private val searchEventsUseCase: SearchEventsUseCase,
    private val searchArtistsUseCase: SearchArtistsUseCase,
    private val searchVenuesUseCase: SearchVenuesUseCase,
    private val searchCitiesUseCase: SearchCitiesUseCase,
    private val getUpcomingArtistEventsUseCase: GetUpcomingArtistEventsUseCase,
    private val enrichSetlistWithAlbumsUseCase: EnrichSetlistWithAlbumsUseCase,
    private val filterPreferences: FilterPreferences,
) : ViewModel() {

    private val _uiState = MutableStateFlow<ConcertUiState>(ConcertUiState.Loading)
    val uiState: StateFlow<ConcertUiState> = _uiState.asStateFlow()

    private val searchQueryFlow = MutableSharedFlow<String>(extraBufferCapacity = 1)
    private val locationQueryFlow = MutableSharedFlow<String>(extraBufferCapacity = 1)
    private var activeJob: Job? = null

    init {
        observeSearchQuery()
        observeLocationQuery()
        loadConcerts()
    }

    private fun observeSearchQuery() {
        viewModelScope.launch {
            searchQueryFlow
                .debounce(500)
                .collect { query ->
                    if (query.length < 3) return@collect
                    performSearch(query)
                }
        }
    }

    private fun observeLocationQuery() {
        viewModelScope.launch {
            locationQueryFlow
                .debounce(300)
                .collect { query ->
                    if (query.isBlank()) return@collect
                    performCitySearch(query)
                }
        }
    }

    private suspend fun performSearch(query: String) {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        try {
            val artists = try { searchArtistsUseCase(query) } catch (_: Exception) { emptyList() }
            val venues = try { searchVenuesUseCase(query) } catch (_: Exception) { emptyList() }

            val events = current.allConcerts
                .filter { it.artistName.contains(query, ignoreCase = true) || it.venue.contains(query, ignoreCase = true) }
                .map { SearchSuggestion.EventSuggestion(it.artistName, it.id, imageUrl = it.imageUrl) }
                .distinctBy { it.displayName }

            val suggestions = buildList<SearchSuggestion> {
                addAll(artists.take(5))
                addAll(venues.take(5))
                addAll(events.take(5))
            }

            val updated = _uiState.value as? ConcertUiState.Success ?: return
            if (updated.searchQuery != query) return
            _uiState.value = updated.copy(
                searchSuggestions = suggestions,
                isSearchDropdownVisible = suggestions.isNotEmpty(),
                allArtistSuggestions = artists,
                allVenueSuggestions = venues,
                allEventSuggestions = events,
            )
        } catch (_: Exception) { }
    }

    private suspend fun performCitySearch(query: String) {
        try {
            val cities = searchCitiesUseCase(query)
            val updated = _uiState.value as? ConcertUiState.Success ?: return
            if (updated.locationQuery != query) return
            _uiState.value = updated.copy(
                citySuggestions = cities,
                isCityDropdownVisible = cities.isNotEmpty(),
            )
        } catch (_: Exception) { }
    }

    fun loadConcerts() {
        viewModelScope.launch {
            _uiState.value = ConcertUiState.Loading
            try {
                val genres = getGenresUseCase()
                val locationFilter = filterPreferences.locationFilter.first()
                val savedGenre = filterPreferences.selectedGenre.first()
                _uiState.value = ConcertUiState.Success(
                    concerts = emptyList(),
                    allConcerts = emptyList(),
                    genres = genres,
                    selectedGenre = savedGenre,
                    searchQuery = "",
                    searchSuggestions = emptyList(),
                    isSearchDropdownVisible = false,
                    isLoadingEvents = true,
                    locationFilter = locationFilter,
                    locationQuery = locationFilter.displayName,
                    citySuggestions = emptyList(),
                    isCityDropdownVisible = false,
                    isLocationExpanded = false,
                )
                val events = searchEventsUseCase(
                    venueCity = locationFilter.city,
                    venueCountry = locationFilter.country,
                )
                _uiState.value = (_uiState.value as? ConcertUiState.Success)?.copy(
                    concerts = applyClientFilters(events, savedGenre),
                    allConcerts = events,
                    isLoadingEvents = false,
                ) ?: return@launch
            } catch (e: Exception) {
                _uiState.value = ConcertUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        _uiState.value = current.copy(searchQuery = query)
        if (query.isBlank()) {
            _uiState.value = (_uiState.value as? ConcertUiState.Success)?.copy(
                searchSuggestions = emptyList(),
                isSearchDropdownVisible = false,
            ) ?: return
            return
        }
        searchQueryFlow.tryEmit(query)
    }

    fun onArtistSuggestionSelected(artistMbid: String, artistName: String) {
        activeJob?.cancel()
        activeJob = viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            _uiState.value = current.copy(
                searchQuery = artistName,
                searchSuggestions = emptyList(),
                isSearchDropdownVisible = false,
                isLoadingEvents = true,
                activeArtistMbid = artistMbid,
                activeVenueId = null,
            )
            try {
                val events = searchEventsUseCase(
                    artistMbid = artistMbid,
                )
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(
                    allConcerts = events,
                    concerts = applyClientFilters(events, updated.selectedGenre),
                    isLoadingEvents = false,
                )
            } catch (_: Exception) {
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(isLoadingEvents = false)
            }
        }
    }

    fun onVenueSuggestionSelected(venueId: String, venueName: String) {
        activeJob?.cancel()
        activeJob = viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            _uiState.value = current.copy(
                searchQuery = venueName,
                searchSuggestions = emptyList(),
                isSearchDropdownVisible = false,
                isLoadingEvents = true,
                activeVenueId = venueId,
                activeArtistMbid = null,
            )
            try {
                val events = searchEventsUseCase(
                    venueId = venueId,
                )
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(
                    allConcerts = events,
                    concerts = applyClientFilters(events, updated.selectedGenre),
                    isLoadingEvents = false,
                )
            } catch (_: Exception) {
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(isLoadingEvents = false)
            }
        }
    }

    fun onClearSearch() {
        activeJob?.cancel()
        activeJob = viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            _uiState.value = current.copy(
                searchQuery = "",
                searchSuggestions = emptyList(),
                isSearchDropdownVisible = false,
                isLoadingEvents = true,
                activeArtistMbid = null,
                activeVenueId = null,
            )
            fetchEventsByLocation()
        }
    }

    fun onGenreSelected(genre: Genre?) {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        _uiState.value = current.copy(
            selectedGenre = genre,
            concerts = applyClientFilters(current.allConcerts, genre),
            isGenreExpanded = false,
        )
        viewModelScope.launch { filterPreferences.setSelectedGenre(genre) }
    }

    fun onLocationQueryChanged(query: String) {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        _uiState.value = current.copy(locationQuery = query)
        if (query.isBlank()) {
            _uiState.value = (_uiState.value as? ConcertUiState.Success)?.copy(
                citySuggestions = emptyList(),
                isCityDropdownVisible = false,
            ) ?: return
            return
        }
        locationQueryFlow.tryEmit(query)
    }

    fun onCitySuggestionSelected(city: CitySuggestion) {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        val filter = LocationFilter(
            city = city.cityName,
            country = city.countryCode,
            displayName = city.displayName,
        )
        _uiState.value = current.copy(
            locationFilter = filter,
            locationQuery = city.displayName,
            citySuggestions = emptyList(),
            isCityDropdownVisible = false,
            activeArtistMbid = null,
            activeVenueId = null,
            searchQuery = "",
        )
        viewModelScope.launch { filterPreferences.setLocationFilter(filter) }
        reloadEvents()
    }

    fun onToggleLocationExpanded() {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        _uiState.value = current.copy(isLocationExpanded = !current.isLocationExpanded)
    }

    fun onToggleGenreExpanded() {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        _uiState.value = current.copy(isGenreExpanded = !current.isGenreExpanded)
    }

    fun onClearLocation() {
        val current = _uiState.value as? ConcertUiState.Success ?: return
        _uiState.value = current.copy(
            locationQuery = "",
            citySuggestions = emptyList(),
            isCityDropdownVisible = false,
        )
    }

    private fun reloadEvents() {
        activeJob?.cancel()
        activeJob = viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            _uiState.value = current.copy(isLoadingEvents = true)
            try {
                val events = searchEventsUseCase(
                    artistMbid = current.activeArtistMbid,
                    venueId = current.activeVenueId,
                    venueCity = if (current.activeArtistMbid == null && current.activeVenueId == null) current.locationFilter.city else null,
                    venueCountry = if (current.activeArtistMbid == null && current.activeVenueId == null) current.locationFilter.country else null,
                )
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(
                    allConcerts = events,
                    concerts = applyClientFilters(events, updated.selectedGenre),
                    isLoadingEvents = false,
                )
            } catch (_: Exception) {
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(isLoadingEvents = false)
            }
        }
    }

    private fun fetchEventsByLocation() {
        viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            try {
                val events = searchEventsUseCase(
                    venueCity = current.locationFilter.city,
                    venueCountry = current.locationFilter.country,
                )
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(
                    allConcerts = events,
                    concerts = applyClientFilters(events, updated.selectedGenre),
                    isLoadingEvents = false,
                )
            } catch (_: Exception) {
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(isLoadingEvents = false)
            }
        }
    }

    fun onNavigateToArtistDetail(artistMbid: String, name: String, imageUrl: String?) {
        viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            _uiState.value = current.copy(
                isDetailLoading = true,
                detailConcerts = emptyList(),
                detailPastConcerts = emptyList(),
                selectedArtistName = name,
                selectedArtistImageUrl = imageUrl,
            )
            try {
                val upcoming = getUpcomingArtistEventsUseCase(name)
                val pastEvents = searchEventsUseCase(artistMbid = artistMbid)
                val today = LocalDate.now()
                val past = pastEvents
                    .filter { it.datetime != null && it.datetime.isBefore(today) }
                    .sortedByDescending { it.datetime }
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(
                    detailConcerts = upcoming,
                    detailPastConcerts = past,
                    isDetailLoading = false,
                )
            } catch (_: Exception) {
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(isDetailLoading = false)
            }
        }
    }

    fun onNavigateToVenueDetail(venueId: String, name: String, city: String, lat: Double, lng: Double) {
        viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            _uiState.value = current.copy(
                isDetailLoading = true,
                detailConcerts = emptyList(),
                selectedVenueName = name,
                selectedVenueCity = city,
                selectedVenueLat = lat,
                selectedVenueLng = lng,
            )
            try {
                val events = searchEventsUseCase(venueId = venueId)
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(
                    detailConcerts = events,
                    isDetailLoading = false,
                )
            } catch (_: Exception) {
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(isDetailLoading = false)
            }
        }
    }

    fun loadAlbumDistribution(concertId: String) {
        viewModelScope.launch {
            val current = _uiState.value as? ConcertUiState.Success ?: return@launch
            val concert = current.allConcerts.find { it.id == concertId }
                ?: current.detailConcerts.find { it.id == concertId }
                ?: current.detailPastConcerts.find { it.id == concertId }
                ?: return@launch
            if (concert.setlist.isEmpty()) return@launch

            _uiState.value = current.copy(isAlbumDistributionLoading = true, albumDistribution = emptyMap())
            try {
                val enriched = enrichSetlistWithAlbumsUseCase(concert.artistName, concert.setlist)
                val distribution = enriched
                    .filter { !it.isTape && it.coverArtist == null }
                    .mapNotNull { it.albumName }
                    .groupingBy { it }
                    .eachCount()
                    .entries
                    .sortedByDescending { it.value }
                    .associate { it.key to it.value }
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(
                    albumDistribution = distribution,
                    isAlbumDistributionLoading = false,
                )
            } catch (_: Exception) {
                val updated = _uiState.value as? ConcertUiState.Success ?: return@launch
                _uiState.value = updated.copy(isAlbumDistributionLoading = false)
            }
        }
    }

    private fun applyClientFilters(
        concerts: List<Concert>,
        genre: Genre?,
    ): List<Concert> {
        if (genre == null) return concerts
        return concerts.filter { it.genreId == genre.id }
    }
}
