package com.algodrill.concerts.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.rememberAsyncImagePainter
import com.algodrill.concerts.R
import com.algodrill.concerts.domain.model.CitySuggestion
import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.model.Genre
import com.algodrill.concerts.domain.model.SearchSuggestion
import com.algodrill.concerts.ui.component.ShimmerConcertCard
import com.algodrill.designsystem.component.atom.Icon
import com.algodrill.designsystem.component.atom.Image
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.chip.FilterChip
import com.algodrill.designsystem.component.atom.textbutton.TextButton
import com.algodrill.designsystem.component.molecule.ConcertCard
import com.algodrill.designsystem.component.molecule.SearchBar
import com.algodrill.designsystem.component.molecule.SuggestionItem
import com.algodrill.designsystem.component.organism.EmptyView
import com.algodrill.designsystem.component.organism.ErrorView
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.Close
import com.algodrill.designsystem.component.token.icon.filled.MapPin
import com.algodrill.designsystem.component.token.icon.filled.Settings
import com.algodrill.designsystem.component.token.icon.outlined.MagnifyingGlass
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun ConcertListScreen(
    onSettingsClick: () -> Unit = {},
    onConcertClick: (String) -> Unit = {},
    onArtistClick: (String, String, String?) -> Unit = { _, _, _ -> },
    onVenueClick: (String, String, String, Double, Double) -> Unit = { _, _, _, _, _ -> },
    onEventClick: (String) -> Unit = {},
    onSeeAllArtists: () -> Unit = {},
    onSeeAllVenues: () -> Unit = {},
    onSeeAllEvents: () -> Unit = {},
    viewModel: ConcertViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ConcertListContent(
        uiState = uiState,
        onRetry = viewModel::loadConcerts,
        onSettingsClick = onSettingsClick,
        onConcertClick = onConcertClick,
        onGenreSelected = viewModel::onGenreSelected,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        onArtistSuggestionSelected = viewModel::onArtistSuggestionSelected,
        onVenueSuggestionSelected = viewModel::onVenueSuggestionSelected,
        onClearSearch = viewModel::onClearSearch,
        onLocationQueryChanged = viewModel::onLocationQueryChanged,
        onCitySuggestionSelected = viewModel::onCitySuggestionSelected,
        onToggleLocationExpanded = viewModel::onToggleLocationExpanded,
        onToggleGenreExpanded = viewModel::onToggleGenreExpanded,
        onClearLocation = viewModel::onClearLocation,
        onArtistClick = onArtistClick,
        onVenueClick = onVenueClick,
        onEventClick = onEventClick,
        onSeeAllArtists = onSeeAllArtists,
        onSeeAllVenues = onSeeAllVenues,
        onSeeAllEvents = onSeeAllEvents,
        modifier = modifier,
    )
}

@Composable
internal fun ConcertListContent(
    uiState: ConcertUiState,
    onRetry: () -> Unit,
    onSettingsClick: () -> Unit = {},
    onConcertClick: (String) -> Unit = {},
    onGenreSelected: (Genre?) -> Unit = {},
    onSearchQueryChanged: (String) -> Unit = {},
    onArtistSuggestionSelected: (String, String) -> Unit = { _, _ -> },
    onVenueSuggestionSelected: (String, String) -> Unit = { _, _ -> },
    onClearSearch: () -> Unit = {},
    onLocationQueryChanged: (String) -> Unit = {},
    onCitySuggestionSelected: (CitySuggestion) -> Unit = {},
    onToggleLocationExpanded: () -> Unit = {},
    onToggleGenreExpanded: () -> Unit = {},
    onClearLocation: () -> Unit = {},
    onArtistClick: (String, String, String?) -> Unit = { _, _, _ -> },
    onVenueClick: (String, String, String, Double, Double) -> Unit = { _, _, _, _, _ -> },
    onEventClick: (String) -> Unit = {},
    onSeeAllArtists: () -> Unit = {},
    onSeeAllVenues: () -> Unit = {},
    onSeeAllEvents: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(FlowTheme.radius.none),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(
                        start = FlowTheme.space.m,
                        top = FlowTheme.space.l,
                        end = FlowTheme.space.m,
                        bottom = FlowTheme.space.s,
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.concerts_title),
                    style = FlowTheme.typography.Main.large.extraBold,
                )
                Icon(
                    imageVector = Icons.Filled.Settings,
                    contentDescription = stringResource(R.string.cd_settings_button),
                    tint = FlowTheme.colors.onSurface,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable(onClick = onSettingsClick),
                )
            }

            if (uiState is ConcertUiState.Success) {
                SearchSection(
                    query = uiState.searchQuery,
                    suggestions = uiState.searchSuggestions,
                    isDropdownVisible = uiState.isSearchDropdownVisible,
                    onQueryChanged = onSearchQueryChanged,
                    onArtistSuggestionSelected = onArtistSuggestionSelected,
                    onVenueSuggestionSelected = onVenueSuggestionSelected,
                    onClear = onClearSearch,
                    onArtistClick = onArtistClick,
                    onVenueClick = onVenueClick,
                    onEventClick = onEventClick,
                    hasMoreArtists = uiState.allArtistSuggestions.size > 5,
                    hasMoreVenues = uiState.allVenueSuggestions.size > 5,
                    hasMoreEvents = uiState.allEventSuggestions.size > 5,
                    onSeeAllArtists = onSeeAllArtists,
                    onSeeAllVenues = onSeeAllVenues,
                    onSeeAllEvents = onSeeAllEvents,
                )

                FilterChipsRow(
                    isLocationExpanded = uiState.isLocationExpanded,
                    isGenreExpanded = uiState.isGenreExpanded,
                    selectedGenre = uiState.selectedGenre,
                    onToggleLocationExpanded = onToggleLocationExpanded,
                    onToggleGenreExpanded = onToggleGenreExpanded,
                )

                AnimatedVisibility(visible = uiState.isLocationExpanded) {
                    LocationFilterSection(
                        locationQuery = uiState.locationQuery,
                        citySuggestions = uiState.citySuggestions,
                        isCityDropdownVisible = uiState.isCityDropdownVisible,
                        onLocationQueryChanged = onLocationQueryChanged,
                        onCitySuggestionSelected = onCitySuggestionSelected,
                        onClearLocation = onClearLocation,
                    )
                }

                AnimatedVisibility(visible = uiState.isGenreExpanded) {
                    GenreFilterSection(
                        genres = uiState.genres,
                        selectedGenre = uiState.selectedGenre,
                        onGenreSelected = onGenreSelected,
                    )
                }
            }

            val contentKey = when (uiState) {
                is ConcertUiState.Loading -> "loading"
                is ConcertUiState.Success -> when {
                    uiState.isLoadingEvents -> "loading"
                    uiState.concerts.isEmpty() -> "empty"
                    else -> "success"
                }

                is ConcertUiState.Error -> "error"
            }

            AnimatedContent(
                targetState = contentKey,
                transitionSpec = {
                    fadeIn(tween(Motion.MEDIUM)) togetherWith fadeOut(tween(Motion.MEDIUM))
                },
                label = "content-crossfade",
            ) { state ->
                when (state) {
                    "loading" -> LoadingContent()
                    "empty" -> EmptyContent()
                    "success" -> {
                        val successState = uiState as? ConcertUiState.Success
                        if (successState != null) {
                            SuccessContent(
                                concerts = successState.concerts,
                                onConcertClick = onConcertClick,
                            )
                        }
                    }

                    "error" -> {
                        val errorState = uiState as? ConcertUiState.Error
                        if (errorState != null) {
                            ErrorContent(
                                message = errorState.message,
                                onRetry = onRetry,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChipsRow(
    isLocationExpanded: Boolean,
    isGenreExpanded: Boolean,
    selectedGenre: Genre?,
    onToggleLocationExpanded: () -> Unit,
    onToggleGenreExpanded: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.xs),
        horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
    ) {
        FilterChip(
            text = stringResource(R.string.filter_location_label),
            selected = isLocationExpanded,
            onClick = onToggleLocationExpanded,
        )
        FilterChip(
            text = if (selectedGenre != null) selectedGenre.name else stringResource(R.string.filter_genre_label),
            selected = isGenreExpanded,
            onClick = onToggleGenreExpanded,
        )
    }
}


@Composable
private fun LocationFilterSection(
    locationQuery: String,
    citySuggestions: List<CitySuggestion>,
    isCityDropdownVisible: Boolean,
    onLocationQueryChanged: (String) -> Unit,
    onCitySuggestionSelected: (CitySuggestion) -> Unit,
    onClearLocation: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val locationDescription = stringResource(R.string.cd_apply_location_filter)

    Column(
        modifier = modifier.padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = locationDescription },
            shape = RoundedCornerShape(FlowTheme.radius.l),
            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
            ) {
                Icon(
                    imageVector = Icons.Outlined.MagnifyingGlass,
                    contentDescription = null,
                    tint = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                    modifier = Modifier.size(20.dp),
                )
                BasicTextField(
                    value = locationQuery,
                    onValueChange = onLocationQueryChanged,
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    textStyle = FlowTheme.typography.Main.small.regular.copy(
                        color = FlowTheme.colors.onSurface,
                    ),
                    cursorBrush = SolidColor(FlowTheme.colors.primary),
                    decorationBox = { innerTextField ->
                        Box {
                            if (locationQuery.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.filter_location_city),
                                    style = FlowTheme.typography.Main.small.regular,
                                    color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                                )
                            }
                            innerTextField()
                        }
                    },
                )
                if (locationQuery.isNotEmpty()) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.cd_clear_search),
                        tint = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { onClearLocation() },
                    )
                }
            }
        }

        if (isCityDropdownVisible) {
            Surface(
                shape = RoundedCornerShape(FlowTheme.radius.m),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 200.dp)
                    .padding(top = FlowTheme.space.xs),
            ) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    citySuggestions.forEach { city ->
                        Text(
                            text = city.displayName,
                            style = FlowTheme.typography.Main.small.regular,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onCitySuggestionSelected(city)
                                    keyboardController?.hide()
                                }
                                .padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GenreFilterSection(
    genres: List<Genre>,
    selectedGenre: Genre?,
    onGenreSelected: (Genre?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val filterDescription = stringResource(R.string.cd_genre_filter)

    Column(
        modifier = modifier.padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
    ) {
        Surface(
            shape = RoundedCornerShape(FlowTheme.radius.m),
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = filterDescription },
        ) {
            Column {
                Text(
                    text = stringResource(R.string.genre_all),
                    style = FlowTheme.typography.Main.small.regular,
                    color = if (selectedGenre == null) FlowTheme.colors.primary else FlowTheme.colors.onSurface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onGenreSelected(null) }
                        .padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
                )
                genres.forEach { genre ->
                    Text(
                        text = genre.name,
                        style = FlowTheme.typography.Main.small.regular,
                        color = if (selectedGenre?.id == genre.id) FlowTheme.colors.primary else FlowTheme.colors.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onGenreSelected(genre) }
                            .padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchSection(
    query: String,
    suggestions: List<SearchSuggestion>,
    isDropdownVisible: Boolean,
    onQueryChanged: (String) -> Unit,
    onArtistSuggestionSelected: (String, String) -> Unit,
    onVenueSuggestionSelected: (String, String) -> Unit,
    onClear: () -> Unit,
    onArtistClick: (String, String, String?) -> Unit,
    onVenueClick: (String, String, String, Double, Double) -> Unit,
    onEventClick: (String) -> Unit,
    hasMoreArtists: Boolean,
    hasMoreVenues: Boolean,
    hasMoreEvents: Boolean,
    onSeeAllArtists: () -> Unit,
    onSeeAllVenues: () -> Unit,
    onSeeAllEvents: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    val artists = suggestions.filterIsInstance<SearchSuggestion.ArtistSuggestion>()
    val venues = suggestions.filterIsInstance<SearchSuggestion.VenueSuggestion>()
    val events = suggestions.filterIsInstance<SearchSuggestion.EventSuggestion>()

    SearchBar(
        query = query,
        onQueryChanged = onQueryChanged,
        onClear = onClear,
        placeholder = stringResource(R.string.search_placeholder),
        isDropdownVisible = isDropdownVisible,
        modifier = modifier.padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
    ) {
        if (artists.isNotEmpty()) {
            SuggestionSectionHeader(stringResource(R.string.search_section_artists))
            artists.forEach { suggestion ->
                SuggestionItem(
                    leadingContent = {
                        Image(
                            painter = rememberAsyncImagePainter(model = suggestion.imageUrl),
                            contentDescription = stringResource(R.string.cd_artist_suggestion_image, suggestion.displayName),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    },
                    text = suggestion.displayName,
                    onClick = {
                        onArtistClick(suggestion.artistMbid, suggestion.artistName, suggestion.imageUrl)
                        keyboardController?.hide()
                    },
                )
            }
            if (hasMoreArtists) {
                TextButton(
                    text = stringResource(R.string.search_see_all_artists),
                    onClick = {
                        onSeeAllArtists()
                        keyboardController?.hide()
                    },
                )
            }
        }

        if (venues.isNotEmpty()) {
            SuggestionSectionHeader(stringResource(R.string.search_section_venues))
            venues.forEach { suggestion ->
                SuggestionItem(
                    leadingContent = {
                        Icon(
                            imageVector = Icons.Filled.MapPin,
                            contentDescription = stringResource(R.string.cd_venue_location),
                            tint = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                            modifier = Modifier.size(20.dp),
                        )
                    },
                    text = suggestion.displayName,
                    onClick = {
                        onVenueClick(
                            suggestion.venueId,
                            suggestion.venueName,
                            suggestion.city,
                            suggestion.lat,
                            suggestion.lng,
                        )
                        keyboardController?.hide()
                    },
                )
            }
            if (hasMoreVenues) {
                TextButton(
                    text = stringResource(R.string.search_see_all_venues),
                    onClick = {
                        onSeeAllVenues()
                        keyboardController?.hide()
                    },
                )
            }
        }

        if (events.isNotEmpty()) {
            SuggestionSectionHeader(stringResource(R.string.search_section_events))
            events.forEach { suggestion ->
                SuggestionItem(
                    leadingContent = {
                        Image(
                            painter = rememberAsyncImagePainter(model = suggestion.imageUrl),
                            contentDescription = stringResource(R.string.cd_event_suggestion_image, suggestion.displayName),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    },
                    text = suggestion.displayName,
                    onClick = {
                        onEventClick(suggestion.eventId)
                        keyboardController?.hide()
                    },
                )
            }
            if (hasMoreEvents) {
                TextButton(
                    text = stringResource(R.string.search_see_all_events),
                    onClick = {
                        onSeeAllEvents()
                        keyboardController?.hide()
                    },
                )
            }
        }
    }
}


@Composable
private fun SuggestionSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = title,
        style = FlowTheme.typography.Main.small.semiBold,
        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
        modifier = modifier.padding(
            horizontal = FlowTheme.space.m,
            vertical = FlowTheme.space.xs,
        ),
    )
}

@Composable
private fun LoadingContent(modifier: Modifier = Modifier) {
    val loadingDescription = stringResource(R.string.cd_concerts_loading)
    Column(
        modifier = modifier
            .padding(horizontal = FlowTheme.space.m)
            .navigationBarsPadding()
            .semantics { contentDescription = loadingDescription },
        verticalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
    ) {
        repeat(5) {
            ShimmerConcertCard()
        }
    }
}

@Composable
private fun EmptyContent(modifier: Modifier = Modifier) {
    EmptyView(
        message = stringResource(R.string.concerts_no_results),
        modifier = modifier.navigationBarsPadding(),
    )
}

@Composable
private fun SuccessContent(
    concerts: List<Concert>,
    onConcertClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val listDescription = stringResource(R.string.cd_concert_list)
    val navBarBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    LazyColumn(
        modifier = modifier.semantics { contentDescription = listDescription },
        contentPadding = PaddingValues(
            start = FlowTheme.space.m,
            end = FlowTheme.space.m,
            bottom = navBarBottom,
        ),
        verticalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
    ) {
        items(concerts, key = { it.id }) { concert ->
            val isPast = concert.datetime?.isBefore(java.time.LocalDate.now()) == true
            ConcertCard(
                artistName = concert.artistName,
                datetime = concert.datetime ?: java.time.LocalDate.now(),
                venue = buildString {
                    append(concert.venue)
                    if (concert.city.isNotBlank()) {
                        append(", ")
                        append(concert.city)
                    }
                },
                artistImage = rememberAsyncImagePainter(model = concert.imageUrl),
                isPast = isPast,
                modifier = Modifier
                    .animateItem()
                    .clickable { onConcertClick(concert.id) },
            )
        }
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ErrorView(
        title = stringResource(R.string.concerts_error_title),
        message = message,
        retryText = stringResource(R.string.concerts_retry),
        onRetry = onRetry,
        modifier = modifier.navigationBarsPadding(),
    )
}
