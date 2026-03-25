package com.algodrill.designsystem.component.organism

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.theme.adaptiveValue
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.molecule.ConcertCard
import com.algodrill.designsystem.component.organism.data.ConcertItem
import com.algodrill.designsystem.theme.FlowTheme
import java.time.LocalDate

@Composable
fun ConcertList(
    concerts: List<ConcertItem>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(FlowTheme.space.m),
) {
    val itemSpacing = adaptiveValue(compact = FlowTheme.space.s, medium = FlowTheme.space.m)

    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(itemSpacing),
    ) {
        items(concerts) { concert ->
            ConcertCard(
                artistName = concert.artistName,
                datetime = concert.datetime,
                venue = concert.venue,
                artistImage = concert.artistImage,
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ConcertListPreview() {
    val concerts = listOf(
        ConcertItem("Daft Punk", LocalDate.of(2026, 3, 15), "Stade de France", ColorPainter(Color(0xFF6650A4))),
        ConcertItem("Justice", LocalDate.of(2026, 3, 22), "Olympia", ColorPainter(Color(0xFFD0BCFF))),
        ConcertItem("Air", LocalDate.of(2026, 4, 1), "Zenith Paris", ColorPainter(Color(0xFF625B71))),
    )
    FlowTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            ConcertList(concerts = concerts)
        }
    }
}
