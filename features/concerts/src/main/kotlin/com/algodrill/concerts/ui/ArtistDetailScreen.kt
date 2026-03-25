package com.algodrill.concerts.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import com.algodrill.designsystem.component.token.motion.Motion
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.rememberAsyncImagePainter
import com.algodrill.concerts.R
import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.ui.component.ShimmerConcertCard
import com.algodrill.designsystem.component.atom.CircleIconButton
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.Image
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.theme.FlowTheme
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun ArtistDetailScreen(
    onBack: () -> Unit,
    onConcertClick: (String) -> Unit,
    viewModel: ConcertViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = uiState as? ConcertUiState.Success ?: return

    val screenDescription = stringResource(R.string.cd_artist_detail, state.selectedArtistName ?: "")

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
            // Header image
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                ) {
                    val imageDescription = stringResource(
                        R.string.cd_artist_large_image,
                        state.selectedArtistName ?: "",
                    )
                    Image(
                        painter = rememberAsyncImagePainter(model = state.selectedArtistImageUrl),
                        contentDescription = imageDescription,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, FlowTheme.colors.surface),
                                ),
                            ),
                    )

                    CircleIconButton(
                        imageVector = Icons.Outlined.ArrowLeft,
                        onClick = onBack,
                        accessibilityLabel = stringResource(R.string.cd_back_button),
                        modifier = Modifier
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .padding(start = FlowTheme.space.m, top = FlowTheme.space.s),
                    )
                }
            }

            // Artist name
            item {
                Text(
                    text = state.selectedArtistName ?: "",
                    style = FlowTheme.typography.Main.large.extraBold,
                    modifier = Modifier.padding(
                        horizontal = FlowTheme.space.m,
                        vertical = FlowTheme.space.xs,
                    ),
                )
            }

            // Upcoming concerts section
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
            } else if (state.detailConcerts.isEmpty()) {
                item {
                    Text(
                        text = stringResource(R.string.detail_no_upcoming_concerts),
                        style = FlowTheme.typography.Main.small.regular,
                        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                        modifier = Modifier.padding(
                            horizontal = FlowTheme.space.m,
                            vertical = FlowTheme.space.s,
                        ),
                    )
                }
            } else {
                items(state.detailConcerts, key = { "upcoming_${it.id}" }) { concert ->
                    ArtistConcertItem(
                        concert = concert,
                        isPast = false,
                        modifier = Modifier
                            .animateItem()
                            .clickable { onConcertClick(concert.id) },
                    )
                }
            }

            // Past concerts section
            item {
                Text(
                    text = stringResource(R.string.detail_past_concerts),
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
            } else if (state.detailPastConcerts.isEmpty()) {
                item {
                    Text(
                        text = stringResource(R.string.detail_no_past_concerts),
                        style = FlowTheme.typography.Main.small.regular,
                        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                        modifier = Modifier.padding(
                            horizontal = FlowTheme.space.m,
                            vertical = FlowTheme.space.s,
                        ),
                    )
                }
            } else {
                items(state.detailPastConcerts, key = { "past_${it.id}" }) { concert ->
                    ArtistConcertItem(
                        concert = concert,
                        isPast = true,
                        modifier = Modifier
                            .animateItem()
                            .clickable { onConcertClick(concert.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ArtistConcertItem(
    concert: Concert,
    isPast: Boolean,
    modifier: Modifier = Modifier,
) {
    val date = concert.datetime ?: LocalDate.now()
    val day = date.dayOfMonth.toString()
    val month = date.month.getDisplayName(TextStyle.SHORT, Locale.getDefault()).uppercase()
    val year = date.year.toString()

    val textColor = if (isPast) FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium) else FlowTheme.colors.onSurface
    val secondaryColor = if (isPast) FlowTheme.colors.onSurface.copy(alpha = 0.3f) else FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.m),
    ) {
        // Date block on the left
        Column(
            modifier = Modifier.width(48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = day,
                style = FlowTheme.typography.Main.large.extraBold,
                color = textColor,
            )
            Text(
                text = month,
                style = FlowTheme.typography.Main.xxxSmall.semiBold,
                color = secondaryColor,
            )
            Text(
                text = year,
                style = FlowTheme.typography.Main.xxxSmall.regular,
                color = secondaryColor,
            )
        }

        // Venue info
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(FlowTheme.space.xs),
        ) {
            Text(
                text = concert.venue,
                style = FlowTheme.typography.Main.small.semiBold,
                color = textColor,
                maxLines = 1,
            )
            if (concert.city.isNotBlank()) {
                Text(
                    text = buildString {
                        append(concert.city)
                        if (concert.country.isNotBlank()) {
                            append(", ")
                            append(concert.country)
                        }
                    },
                    style = FlowTheme.typography.Main.xSmall.regular,
                    color = secondaryColor,
                    maxLines = 1,
                )
            }
        }
    }
}
