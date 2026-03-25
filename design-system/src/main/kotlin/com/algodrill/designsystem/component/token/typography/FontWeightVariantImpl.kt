package com.algodrill.designsystem.component.token.typography

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit

internal class FontWeightVariantImpl(
    private val fontFamily: FontFamily,
    private val fontSize: TextUnit,
    private val lineHeight: TextUnit
) : FontWeightVariant {
    override val extraBold: TextStyle
        get() = TextStyle(
            fontFamily = fontFamily,
            fontSize = fontSize,
            fontWeight = FontWeight.ExtraBold,
            lineHeight = lineHeight,
        )
    override val bold: TextStyle
        get() = TextStyle(
            fontFamily = fontFamily,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold,
            lineHeight = lineHeight,
        )

    override val semiBold: TextStyle
        get() = TextStyle(
            fontFamily = fontFamily,
            fontSize = fontSize,
            fontWeight = FontWeight.SemiBold,
            lineHeight = lineHeight,
        )

    override val medium: TextStyle
        get() = TextStyle(
            fontFamily = fontFamily,
            fontSize = fontSize,
            fontWeight = FontWeight.Medium,
            lineHeight = lineHeight,
        )

    override val regular: TextStyle
        get() = TextStyle(
            fontFamily = fontFamily,
            fontSize = fontSize,
            fontWeight = FontWeight.Normal,
            lineHeight = lineHeight,
        )

    override val light: TextStyle
        get() = TextStyle(
            fontFamily = fontFamily,
            fontSize = fontSize,
            fontWeight = FontWeight.Light,
            lineHeight = lineHeight,
        )
}
