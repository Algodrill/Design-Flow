package com.algodrill.designsystem.component.organism.data

import androidx.compose.ui.graphics.painter.Painter
import java.time.LocalDate

data class ConcertItem(
    val artistName: String,
    val datetime: LocalDate,
    val venue: String,
    val artistImage: Painter,
)
