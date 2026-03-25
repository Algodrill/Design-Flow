package com.algodrill.concerts.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.rememberAsyncImagePainter
import com.algodrill.concerts.R
import com.algodrill.concerts.domain.model.Concert
import com.algodrill.concerts.domain.model.SetlistSong
import com.algodrill.designsystem.component.atom.*
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.component.atom.button.Button
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.designsystem.theme.adaptiveValue

@Composable
fun ConcertDetailScreen(
    concertId: String,
    onBack: () -> Unit,
    viewModel: ConcertViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = uiState as? ConcertUiState.Success
    val concert = state?.allConcerts?.find { it.id == concertId }
        ?: state?.detailConcerts?.find { it.id == concertId }
        ?: state?.detailPastConcerts?.find { it.id == concertId }

    if (concert != null) {
        LaunchedEffect(concertId) {
            if (concert.setlist.isNotEmpty()) {
                viewModel.loadAlbumDistribution(concertId)
            }
        }

        ConcertDetailContent(
            concert = concert,
            albumDistribution = state?.albumDistribution ?: emptyMap(),
            isAlbumDistributionLoading = state?.isAlbumDistributionLoading ?: false,
            onBack = onBack,
            modifier = modifier,
        )
    }
}

@Composable
internal fun ConcertDetailContent(
    concert: Concert,
    albumDistribution: Map<String, Int>,
    isAlbumDistributionLoading: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val screenDescription = stringResource(R.string.cd_concert_detail, concert.artistName)
    val uriHandler = LocalUriHandler.current

    Surface(
        modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(FlowTheme.radius.none),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .animateContentSize(animationSpec = tween(Motion.MEDIUM))
                .semantics { contentDescription = screenDescription },
        ) {
            // Header image with back button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(
                        adaptiveValue(
                            compact = 200.dp,
                            medium = 250.dp,
                            expanded = 300.dp,
                        ),
                    ),
            ) {
                val imageDescription = stringResource(R.string.cd_artist_large_image, concert.artistName)
                Image(
                    painter = rememberAsyncImagePainter(model = concert.imageLargeUrl ?: concert.imageUrl),
                    contentDescription = imageDescription,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )

                // Gradient overlay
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

                // Back button
                CircleIconButton(
                    imageVector = Icons.Outlined.ArrowLeft,
                    onClick = onBack,
                    accessibilityLabel = stringResource(R.string.cd_back_button),
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.statusBars)
                        .padding(
                            start = FlowTheme.space.m,
                            top = FlowTheme.space.s,
                        ),
                )
            }

            // Content
            Column(
                modifier = Modifier
                    .padding(horizontal = FlowTheme.space.m)
                    .navigationBarsPadding(),
            ) {
                Text(
                    text = concert.artistName,
                    style = FlowTheme.typography.Main.large.extraBold,
                )

                Spacer(modifier = Modifier.height(FlowTheme.space.m))

                // Date
                Row(
                    horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.concert_detail_date),
                        style = FlowTheme.typography.Main.small.semiBold,
                        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                    )
                    Text(
                        text = concert.date,
                        style = FlowTheme.typography.Main.small.regular,
                    )
                }

                Spacer(modifier = Modifier.height(FlowTheme.space.xs))

                // Venue
                Row(
                    horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.concert_detail_venue),
                        style = FlowTheme.typography.Main.small.semiBold,
                        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                    )
                    Text(
                        text = buildString {
                            append(concert.venue)
                            if (concert.city.isNotBlank()) {
                                append(", ")
                                append(concert.city)
                            }
                            if (concert.region.isNotBlank()) {
                                append(", ")
                                append(concert.region)
                            }
                            if (concert.country.isNotBlank()) {
                                append(" (")
                                append(concert.country)
                                append(")")
                            }
                        },
                        style = FlowTheme.typography.Main.small.regular,
                    )
                }

                // Lineup
                if (concert.lineup.size > 1) {
                    Spacer(modifier = Modifier.height(FlowTheme.space.xs))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.concert_detail_lineup),
                            style = FlowTheme.typography.Main.small.semiBold,
                            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                        )
                        Text(
                            text = concert.lineup.joinToString(", "),
                            style = FlowTheme.typography.Main.small.regular,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(FlowTheme.space.l))

                // Divider
                Divider()

                Spacer(modifier = Modifier.height(FlowTheme.space.l))

                // Buy tickets button
                if (concert.ticketUrl != null) {
                    val ticketsDescription = stringResource(R.string.cd_tickets_button)
                    Button(
                        text = stringResource(R.string.concert_detail_tickets),
                        onClick = { uriHandler.openUri(concert.ticketUrl) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .semantics { contentDescription = ticketsDescription },
                    )

                    Spacer(modifier = Modifier.height(FlowTheme.space.l))
                }

                // Setlist
                if (concert.setlist.isNotEmpty()) {
                    Text(
                        text = stringResource(R.string.detail_setlist),
                        style = FlowTheme.typography.Main.small.semiBold,
                        color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                    )

                    Spacer(modifier = Modifier.height(FlowTheme.space.s))

                    concert.setlist.forEachIndexed { index, song ->
                        SetlistSongRow(index = index + 1, song = song)
                    }

                    Spacer(modifier = Modifier.height(FlowTheme.space.xl))
                }

                // Album distribution chart
                AlbumDistributionChart(
                    albumDistribution = albumDistribution,
                    isLoading = isAlbumDistributionLoading,
                )
            }
        }
    }
}

@Composable
private fun SetlistSongRow(
    index: Int,
    song: SetlistSong,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = FlowTheme.space.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
    ) {
        Text(
            text = "$index.",
            style = FlowTheme.typography.Main.xSmall.regular,
            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = song.name,
                style = FlowTheme.typography.Main.small.regular,
                color = if (song.isTape) {
                    FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium)
                } else {
                    FlowTheme.colors.onSurface
                },
            )
            val subtitle = buildString {
                if (song.isTape) append(stringResource(R.string.detail_song_tape))
                if (song.coverArtist != null) {
                    if (isNotEmpty()) append(" · ")
                    append(stringResource(R.string.detail_song_cover, song.coverArtist))
                }
                if (song.info.isNotBlank()) {
                    if (isNotEmpty()) append(" · ")
                    append(song.info)
                }
            }
            if (subtitle.isNotBlank()) {
                Text(
                    text = subtitle,
                    style = FlowTheme.typography.Main.xSmall.regular,
                    color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                )
            }
        }
    }
}

@Composable
private fun AlbumDistributionChart(
    albumDistribution: Map<String, Int>,
    isLoading: Boolean,
    modifier: Modifier = Modifier,
) {
    if (!isLoading && albumDistribution.isEmpty()) return

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.detail_albums),
            style = FlowTheme.typography.Main.small.semiBold,
            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
        )

        Spacer(modifier = Modifier.height(FlowTheme.space.s))

        if (isLoading) {
            repeat(3) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = FlowTheme.space.xs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(14.dp)
                            .clip(RoundedCornerShape(FlowTheme.radius.xs))
                            .background(FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle)),
                    )
                    Spacer(modifier = Modifier.width(FlowTheme.space.s))
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(20.dp)
                            .clip(RoundedCornerShape(FlowTheme.radius.xs))
                            .background(FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle)),
                    )
                }
            }
        } else {
            val maxCount = albumDistribution.values.maxOrNull() ?: 1
            albumDistribution.forEach { (album, count) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = FlowTheme.space.xs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = album,
                        style = FlowTheme.typography.Main.xSmall.regular,
                        modifier = Modifier.width(100.dp),
                        maxLines = 1,
                    )
                    Spacer(modifier = Modifier.width(FlowTheme.space.s))
                    Box(modifier = Modifier.weight(1f)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction = count.toFloat() / maxCount)
                                .height(20.dp)
                                .clip(RoundedCornerShape(FlowTheme.radius.xs))
                                .background(FlowTheme.colors.primary),
                        )
                    }
                    Spacer(modifier = Modifier.width(FlowTheme.space.s))
                    Text(
                        text = count.toString(),
                        style = FlowTheme.typography.Main.xSmall.semiBold,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(FlowTheme.space.xl))
    }
}
