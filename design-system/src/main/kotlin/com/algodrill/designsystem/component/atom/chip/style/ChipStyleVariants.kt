package com.algodrill.designsystem.component.atom.chip.style

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.designsystem.theme.adaptiveValue

object ChipStyleVariants {

    @Composable
    fun filled(): ChipStyle =
        ChipStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            selectedColor = FlowTheme.colors.primary,
            unselectedColor = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle),
            selectedContentColor = FlowTheme.colors.onPrimary,
            unselectedContentColor = FlowTheme.colors.onSurface,
            shape = RoundedCornerShape(FlowTheme.radius.max),
        )
}
