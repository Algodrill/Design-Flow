package com.algodrill.showcase.screen.molecule

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.molecule.ConcertCard
import com.algodrill.showcase.screen.common.ComponentSection
import java.time.LocalDate

@Composable
fun FlowConcertCardShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "A venir") {
                ConcertCard(
                    artistName = "Daft Punk",
                    datetime = LocalDate.of(2026, 6, 15),
                    venue = "Stade de France",
                    artistImage = ColorPainter(Color(0xFF6650A4)),
                )
            }
        }
        item {
            ComponentSection(title = "Passe") {
                ConcertCard(
                    artistName = "Justice",
                    datetime = LocalDate.of(2025, 1, 10),
                    venue = "Olympia",
                    artistImage = ColorPainter(Color(0xFFD0BCFF)),
                    isPast = true,
                )
            }
        }
        item {
            ComponentSection(title = "Nom long") {
                ConcertCard(
                    artistName = "The Chemical Brothers Live Tour 2026",
                    datetime = LocalDate.of(2026, 9, 22),
                    venue = "Zenith de Paris La Villette",
                    artistImage = ColorPainter(Color(0xFF625B71)),
                )
            }
        }
    }
}
