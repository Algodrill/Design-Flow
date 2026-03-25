package com.algodrill.designsystem.component.token.motion

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.runtime.Immutable

@Immutable
data class Motion(
    val durationShort: Int = SHORT,
    val durationMedium: Int = MEDIUM,
    val durationLong: Int = LONG,
    val easingEmphasized: Easing = EASING_EMPHASIZED,
) {
    companion object {
        const val SHORT = 150
        const val MEDIUM = 300
        const val LONG = 500
        const val SHIMMER = 800

        val EASING_EMPHASIZED: Easing = CubicBezierEasing(0.2f, 0.0f, 0.0f, 1.0f)
    }
}
