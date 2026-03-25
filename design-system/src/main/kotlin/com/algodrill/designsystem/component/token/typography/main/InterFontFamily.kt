package com.algodrill.designsystem.component.token.typography.main

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.*
import com.algodrill.designsystem.R

@OptIn(ExperimentalTextApi::class)
val InterFontFamily =
    FontFamily(
        Font(
            resId = R.font.inter_variable_font,
            variationSettings = FontVariation.Settings(FontVariation.weight(500)),
        ),
        Font(
            resId = R.font.inter_variable_font,
            variationSettings = FontVariation.Settings(FontVariation.weight(700)),
            weight = FontWeight.W700,
        ),
        Font(
            resId = R.font.inter_variable_font,
            variationSettings = FontVariation.Settings(FontVariation.weight(900)),
            weight = FontWeight.W900,
        ),
        Font(
            resId = R.font.inter_italic_variable_font,
            variationSettings = FontVariation.Settings(FontVariation.weight(500)),
            style = FontStyle.Italic,
        ),
        Font(
            resId = R.font.inter_italic_variable_font,
            variationSettings = FontVariation.Settings(FontVariation.weight(700)),
            weight = FontWeight.W700,
            style = FontStyle.Italic,
        ),
        Font(
            resId = R.font.inter_italic_variable_font,
            variationSettings = FontVariation.Settings(FontVariation.weight(900)),
            weight = FontWeight.W900,
            style = FontStyle.Italic,
        ),
    )
