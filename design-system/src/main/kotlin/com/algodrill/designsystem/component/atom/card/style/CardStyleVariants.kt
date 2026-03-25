package com.algodrill.designsystem.component.atom.card.style

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.designsystem.theme.adaptiveValue

object CardStyleVariants {

    @Composable
    fun filled(): CardStyle =
        CardStyle(
            shape = RoundedCornerShape(adaptiveValue(
                compact = FlowTheme.radius.m,
                expanded = FlowTheme.radius.l,
            )),
            containerColor = FlowTheme.colors.primaryContainer,
            contentColor = FlowTheme.colors.onPrimaryContainer,
        )

    @Composable
    fun secondary(): CardStyle =
        CardStyle(
            shape = RoundedCornerShape(adaptiveValue(
                compact = FlowTheme.radius.m,
                expanded = FlowTheme.radius.l,
            )),
            containerColor = FlowTheme.colors.secondaryContainer,
            contentColor = FlowTheme.colors.onSecondaryContainer,
        )

    @Composable
    fun tertiary(): CardStyle =
        CardStyle(
            shape = RoundedCornerShape(adaptiveValue(
                compact = FlowTheme.radius.m,
                expanded = FlowTheme.radius.l,
            )),
            containerColor = FlowTheme.colors.tertiaryContainer,
            contentColor = FlowTheme.colors.onTertiaryContainer,
        )
}
