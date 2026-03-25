package com.algodrill.designsystem.component.atom.textbutton.style

import androidx.compose.runtime.Composable
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.designsystem.theme.adaptiveValue

object TextButtonStyleVariants {

    @Composable
    fun primary(): TextButtonStyle =
        TextButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            color = FlowTheme.colors.primary,
        )

    @Composable
    fun subtle(): TextButtonStyle =
        TextButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.regular,
                expanded = FlowTheme.typography.Main.medium.regular,
            ),
            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
        )

    @Composable
    fun destructive(): TextButtonStyle =
        TextButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            color = FlowTheme.colors.error,
        )
}
