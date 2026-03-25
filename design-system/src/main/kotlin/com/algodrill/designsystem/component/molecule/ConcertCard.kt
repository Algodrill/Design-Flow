package com.algodrill.designsystem.component.molecule

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.algodrill.designsystem.theme.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.R
import com.algodrill.designsystem.theme.adaptiveValue
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.Image
import com.algodrill.designsystem.theme.FlowTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun ConcertCard(
    artistName: String,
    datetime: LocalDate,
    venue: String,
    artistImage: Painter,
    modifier: Modifier = Modifier,
    isPast: Boolean = false,
) {
    val dateFormatted = datetime.format(
        DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(Locale.getDefault())
    )
    val cardContentDescription = stringResource(R.string.cd_concert_card, artistName, dateFormatted, venue)
    val imageContentDescription = stringResource(R.string.cd_artist_image, artistName)

    val day = datetime.dayOfMonth.toString()
    val month = datetime.month.getDisplayName(TextStyle.SHORT, Locale.getDefault()).uppercase()
    val year = datetime.year.toString()

    val textColor = if (isPast) FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium) else FlowTheme.colors.onSurface
    val secondaryTextColor = if (isPast) FlowTheme.colors.onSurface.copy(alpha = 0.3f) else FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.elevated)

    val imageSize = adaptiveValue(compact = 56.dp, medium = 64.dp, expanded = 72.dp)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .semantics { contentDescription = cardContentDescription },
        shape = RoundedCornerShape(FlowTheme.radius.xl),
        color = FlowTheme.colors.surface,
        contentColor = FlowTheme.colors.onSurface,
    ) {
        Row(
            modifier = Modifier.padding(FlowTheme.space.m),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.m),
        ) {
            Image(
                painter = artistImage,
                contentDescription = imageContentDescription,
                modifier = Modifier
                    .size(imageSize)
                    .clip(CircleShape)
                    .then(if (isPast) Modifier.alpha(0.4f) else Modifier),
                contentScale = ContentScale.Crop,
                colorFilter = if (isPast) ColorFilter.tint(
                    color = Color.Gray,
                    blendMode = androidx.compose.ui.graphics.BlendMode.Saturation,
                ) else null,
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(FlowTheme.space.xs),
            ) {
                Text(
                    text = artistName,
                    style = FlowTheme.typography.Main.medium.extraBold,
                    color = textColor,
                    maxLines = 1,
                )
                Text(
                    text = venue,
                    style = FlowTheme.typography.Main.small.regular,
                    color = secondaryTextColor,
                    maxLines = 1,
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.xs),
            ) {
                Text(
                    text = day,
                    style = FlowTheme.typography.Main.xxLarge.extraBold,
                    color = textColor,
                )
                Column {
                    Text(
                        text = month,
                        style = FlowTheme.typography.Main.xxxSmall.semiBold,
                        color = secondaryTextColor,
                    )
                    Text(
                        text = year,
                        style = FlowTheme.typography.Main.xxxSmall.regular,
                        color = secondaryTextColor,
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ConcertCardPreview() {
    FlowTheme {
        ConcertCard(
            artistName = "Daft Punk",
            datetime = LocalDate.of(2026, 3, 15),
            venue = "Stade de France",
            artistImage = ColorPainter(Color(0xFF6650A4)),
            modifier = Modifier.padding(16.dp),
        )
    }
}
