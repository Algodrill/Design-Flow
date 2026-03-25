package com.algodrill.designsystem.component.atom.chip.style

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle

data class ChipStyle(
    val textStyle: TextStyle,
    val selectedColor: Color,
    val unselectedColor: Color,
    val selectedContentColor: Color,
    val unselectedContentColor: Color,
    val shape: Shape,
)
