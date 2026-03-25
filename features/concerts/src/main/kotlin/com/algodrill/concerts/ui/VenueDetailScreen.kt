package com.algodrill.concerts.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.rememberAsyncImagePainter
import com.algodrill.concerts.R
import com.algodrill.concerts.ui.component.ShimmerConcertCard
import com.algodrill.designsystem.component.atom.Icon
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.CircleIconButton
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.component.molecule.ConcertCard
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.MapPin
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.theme.FlowTheme
import java.time.LocalDate

@Composable
fun VenueDetailScreen(
    onBack: () -> Unit,
    onConcertClick: (String) -> Unit,
    viewModel: ConcertViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = uiState as? ConcertUiState.Success ?: return
    val context = LocalContext.current

    val screenDescription = stringResource(R.string.cd_venue_detail, state.selectedVenueName ?: "")

    Surface(
        modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(FlowTheme.radius.none),
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .animateContentSize(animationSpec = tween(Motion.MEDIUM))
                .semantics { contentDescription = screenDescription },
            contentPadding = PaddingValues(
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(),
            ),
        ) {
            // Header
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(FlowTheme.space.m),
                ) {
                    // Back button
                    CircleIconButton(
                        imageVector = Icons.Outlined.ArrowLeft,
                        onClick = onBack,
                        accessibilityLabel = stringResource(R.string.cd_back_button),
                        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle),
                    )

                    Spacer(modifier = Modifier.height(FlowTheme.space.l))

                    // Large location icon
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Surface(
                            modifier = Modifier.size(100.dp),
                            shape = CircleShape,
                            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle),
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Icon(
                                    imageVector = Icons.Filled.MapPin,
                                    contentDescription = stringResource(R.string.cd_venue_location),
                                    tint = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                                    modifier = Modifier.size(48.dp),
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(FlowTheme.space.m))

                    // Venue name
                    Text(
                        text = state.selectedVenueName ?: "",
                        style = FlowTheme.typography.Main.large.extraBold,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    // City — clickable to open Maps
                    if (!state.selectedVenueCity.isNullOrBlank()) {
                        val lat = state.selectedVenueLat
                        val lng = state.selectedVenueLng
                        Text(
                            text = state.selectedVenueCity,
                            style = FlowTheme.typography.Main.small.regular,
                            color = if (lat != 0.0 && lng != 0.0) FlowTheme.colors.primary else FlowTheme.colors.onSurface.copy(
                                alpha = FlowTheme.opacity.high,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .then(
                                    if (lat != 0.0 && lng != 0.0) {
                                        Modifier.clickable {
                                            val uri = "geo:$lat,$lng?q=${Uri.encode(state.selectedVenueName)}".toUri()
                                            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                                        }
                                    } else {
                                        Modifier
                                    },
                                ),
                        )
                    }
                }
            }

            // Section title
            item {
                Text(
                    text = stringResource(R.string.detail_upcoming_concerts),
                    style = FlowTheme.typography.Main.small.semiBold,
                    color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                    modifier = Modifier.padding(
                        horizontal = FlowTheme.space.m,
                        vertical = FlowTheme.space.s,
                    ),
                )
            }

            if (state.isDetailLoading) {
                items(3) {
                    ShimmerConcertCard(
                        modifier = Modifier.padding(horizontal = FlowTheme.space.m),
                    )
                }
            } else {
                items(state.detailConcerts, key = { it.id }) { concert ->
                    ConcertCard(
                        artistName = concert.artistName,
                        datetime = concert.datetime ?: LocalDate.now(),
                        venue = buildString {
                            append(concert.venue)
                            if (concert.city.isNotBlank()) {
                                append(", ")
                                append(concert.city)
                            }
                        },
                        artistImage = rememberAsyncImagePainter(model = concert.imageUrl),
                        isPast = concert.datetime?.isBefore(LocalDate.now()) == true,
                        modifier = Modifier
                            .animateItem()
                            .padding(horizontal = FlowTheme.space.m)
                            .clickable { onConcertClick(concert.id) },
                    )
                }
            }
        }
    }
}
