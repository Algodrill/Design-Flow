package com.algodrill.designsystem.component.token.opacity

import androidx.compose.runtime.Immutable

@Immutable
data class Opacity(
    val transparent: Float = 0.00f,
    val lowest: Float = 0.04f,
    val subtle: Float = 0.08f,
    val low: Float = 0.12f,
    val medium: Float = 0.40f,
    val high: Float = 0.60f,
    val elevated: Float = 0.70f,
    val highest: Float = 0.87f,
    val solid: Float = 1.00f,
)
