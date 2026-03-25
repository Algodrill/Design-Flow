package com.algodrill.showcase.screen.organism

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.organism.data.ConcertItem
import com.algodrill.designsystem.component.organism.ConcertList
import com.algodrill.showcase.screen.common.ComponentSection
import java.time.LocalDate

@Composable
fun FlowConcertListShowcase(modifier: Modifier = Modifier) {
    val sampleConcerts = listOf(
        ConcertItem("Daft Punk", LocalDate.of(2026, 6, 15), "Stade de France", ColorPainter(Color(0xFF6650A4))),
        ConcertItem("Justice", LocalDate.of(2026, 7, 22), "Olympia", ColorPainter(Color(0xFFD0BCFF))),
        ConcertItem("Air", LocalDate.of(2026, 8, 1), "Zenith Paris", ColorPainter(Color(0xFF625B71))),
        ConcertItem("Phoenix", LocalDate.of(2026, 9, 10), "AccorHotels Arena", ColorPainter(Color(0xFF7D5260))),
    )

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Liste de concerts") {
                ConcertList(
                    concerts = sampleConcerts,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp),
                )
            }
        }
        item {
            ComponentSection(title = "Liste vide") {
                ConcertList(
                    concerts = emptyList(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                )
            }
        }
    }
}
