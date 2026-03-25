package com.algodrill.showcase.screen.token.color

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.R

object SampleColors {

    val colorList: List<Pair<Int, Color>>
        @Composable
        get() = listOf(
            R.string.tokens_colorPrimary_text to FlowTheme.colors.primary,
            R.string.tokens_colorOnPrimary_text to FlowTheme.colors.onPrimary,
            R.string.tokens_colorPrimaryContainer_text to FlowTheme.colors.primaryContainer,
            R.string.tokens_colorOnPrimaryContainer_text to FlowTheme.colors.onPrimaryContainer,
            R.string.tokens_colorSecondary_text to FlowTheme.colors.secondary,
            R.string.tokens_colorOnSecondary_text to FlowTheme.colors.onSecondary,
            R.string.tokens_colorSecondaryContainer_text to FlowTheme.colors.secondaryContainer,
            R.string.tokens_colorOnSecondaryContainer_text to FlowTheme.colors.onSecondaryContainer,
            R.string.tokens_colorTertiary_text to FlowTheme.colors.tertiary,
            R.string.tokens_colorOnTertiary_text to FlowTheme.colors.onTertiary,
            R.string.tokens_colorTertiaryContainer_text to FlowTheme.colors.tertiaryContainer,
            R.string.tokens_colorOnTertiaryContainer_text to FlowTheme.colors.onTertiaryContainer,
            R.string.tokens_colorBackground_text to FlowTheme.colors.background,
            R.string.tokens_colorOnBackground_text to FlowTheme.colors.onBackground,
            R.string.tokens_colorSurface_text to FlowTheme.colors.surface,
            R.string.tokens_colorOnSurface_text to FlowTheme.colors.onSurface,
            R.string.tokens_colorError_text to FlowTheme.colors.error,
            R.string.tokens_colorOnError_text to FlowTheme.colors.onError,
            R.string.tokens_colorErrorContainer_text to FlowTheme.colors.errorContainer,
            R.string.tokens_colorOnErrorContainer_text to FlowTheme.colors.onErrorContainer,
        )
}
