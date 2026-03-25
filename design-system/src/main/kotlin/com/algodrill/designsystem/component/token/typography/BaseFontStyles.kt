package com.algodrill.designsystem.component.token.typography

import androidx.compose.ui.text.font.FontFamily

abstract class BaseFontStyles(private val fontFamily: FontFamily) : FontStyles {
    override val xxxxxxLarge: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxxxxxLarge, LineHeights.XxLarge)

    override val xxxxxLarge: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxxxxLarge, LineHeights.XxLarge)

    override val xxxxLarge: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxxxLarge, LineHeights.XLarge)

    override val xxxLarge: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxxLarge, LineHeights.XLarge)

    override val xxLarge: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxLarge, LineHeights.Large)

    override val xLarge: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XLarge, LineHeights.Medium)

    override val large: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.Large, LineHeights.Small)

    override val medium: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.Medium, LineHeights.Small)

    override val small: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.Small, LineHeights.Small)

    override val xSmall: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XSmall, LineHeights.XSmall)

    override val xxSmall: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxSmall, LineHeights.XSmall)

    override val xxxSmall: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxxSmall, LineHeights.XxSmall)

    override val xxxxSmall: FontWeightVariant
        get() = FontWeightVariantImpl(fontFamily, FontSizes.XxxxSmall, LineHeights.XxSmall)
}
