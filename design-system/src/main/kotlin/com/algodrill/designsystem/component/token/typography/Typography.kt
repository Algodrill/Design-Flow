package com.algodrill.designsystem.component.token.typography

import com.algodrill.designsystem.component.token.typography.alternate.MontserratFontFamily
import com.algodrill.designsystem.component.token.typography.main.InterFontFamily

private val MainFontFamily = InterFontFamily
private val AlternateFontFamily = MontserratFontFamily

object MainFonts : BaseFontStyles(MainFontFamily)
object AlternateFonts : BaseFontStyles(AlternateFontFamily)

object Typography {
    val Main = MainFonts
    val Alternate = AlternateFonts
}
