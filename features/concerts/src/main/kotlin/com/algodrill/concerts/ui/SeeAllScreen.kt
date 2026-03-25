package com.algodrill.concerts.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.rememberAsyncImagePainter
import com.algodrill.concerts.R
import com.algodrill.designsystem.component.atom.*
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.component.molecule.SuggestionItem
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.MapPin
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun SeeAllArtistsScreen(
    onBack: () -> Unit,
    onArtistClick: (String, String, String?) -> Unit,
    viewModel: ConcertViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = uiState as? ConcertUiState.Success ?: return

    SeeAllContent(
        title = stringResource(R.string.see_all_title_artists),
        onBack = onBack,
        modifier = modifier,
    ) {
        items(state.allArtistSuggestions) { suggestion ->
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
                onClick = { onArtistClick(suggestion.artistMbid, suggestion.artistName, suggestion.imageUrl) },
                modifier = Modifier.animateItem(),
            )
        }
    }
}

@Composable
fun SeeAllVenuesScreen(
    onBack: () -> Unit,
    onVenueClick: (String, String, String, Double, Double) -> Unit,
    viewModel: ConcertViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = uiState as? ConcertUiState.Success ?: return

    SeeAllContent(
        title = stringResource(R.string.see_all_title_venues),
        onBack = onBack,
        modifier = modifier,
    ) {
        items(state.allVenueSuggestions) { suggestion ->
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
                },
                modifier = Modifier.animateItem(),
            )
        }
    }
}

@Composable
fun SeeAllEventsScreen(
    onBack: () -> Unit,
    onEventClick: (String) -> Unit,
    viewModel: ConcertViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = uiState as? ConcertUiState.Success ?: return

    SeeAllContent(
        title = stringResource(R.string.see_all_title_events),
        onBack = onBack,
        modifier = modifier,
    ) {
        items(state.allEventSuggestions) { suggestion ->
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
                onClick = { onEventClick(suggestion.eventId) },
                modifier = Modifier.animateItem(),
            )
        }
    }
}

@Composable
private fun SeeAllContent(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit,
) {
    val screenDescription = stringResource(R.string.cd_see_all, title)

    Surface(
        modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(FlowTheme.radius.none),
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .semantics { contentDescription = screenDescription },
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(FlowTheme.space.m),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.m),
                ) {
                    CircleIconButton(
                        imageVector = Icons.Outlined.ArrowLeft,
                        onClick = onBack,
                        accessibilityLabel = stringResource(R.string.cd_back_button),
                        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle),
                    )
                    Text(
                        text = title,
                        style = FlowTheme.typography.Main.large.extraBold,
                    )
                }
            }

            content()
        }
    }
}

