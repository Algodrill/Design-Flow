package com.algodrill.showcase.screen.token.typography

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import com.algodrill.designsystem.theme.FlowTheme

object SampleTypography {
    @Composable
    fun mainFontCollection(): List<Pair<String, TextStyle>> = typographyCollection(FlowTheme.typography.Main, "Main")

    @Composable
    fun alternateFontCollection(): List<Pair<String, TextStyle>> = typographyCollection(FlowTheme.typography.Alternate, "Alternate")

    @Composable
    private fun typographyCollection(fonts: com.algodrill.designsystem.component.token.typography.FontStyles, prefix: String): List<Pair<String, TextStyle>> {
        return listOf(
            "xxxxxxLarge" to fonts.xxxxxxLarge,
            "xxxxxLarge" to fonts.xxxxxLarge,
            "xxxxLarge" to fonts.xxxxLarge,
            "xxxLarge" to fonts.xxxLarge,
            "xxLarge" to fonts.xxLarge,
            "xLarge" to fonts.xLarge,
            "large" to fonts.large,
            "medium" to fonts.medium,
            "small" to fonts.small,
            "xSmall" to fonts.xSmall,
            "xxSmall" to fonts.xxSmall,
            "xxxSmall" to fonts.xxxSmall,
            "xxxxSmall" to fonts.xxxxSmall,
        ).flatMap { (sizeName, variant) ->
            listOf(
                "${prefix}_${sizeName}_extraBold" to variant.extraBold,
                "${prefix}_${sizeName}_bold" to variant.bold,
                "${prefix}_${sizeName}_semiBold" to variant.semiBold,
                "${prefix}_${sizeName}_medium" to variant.medium,
                "${prefix}_${sizeName}_regular" to variant.regular,
                "${prefix}_${sizeName}_light" to variant.light,
            )
        }
    }
}
