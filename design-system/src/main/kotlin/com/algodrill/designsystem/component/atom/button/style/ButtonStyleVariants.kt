package com.algodrill.designsystem.component.atom.button.style

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.designsystem.theme.adaptiveValue

object ButtonStyleVariants {

    @Composable
    fun primary(): ButtonStyle =
        ButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            containerColor = FlowTheme.colors.primary,
            contentColor = FlowTheme.colors.onPrimary,
            shape = RoundedCornerShape(FlowTheme.radius.m),
        )

    @Composable
    fun secondary(): ButtonStyle =
        ButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            containerColor = FlowTheme.colors.secondary,
            contentColor = FlowTheme.colors.onSecondary,
            shape = RoundedCornerShape(FlowTheme.radius.m),
        )
}
