package com.algodrill.showcase.screen.token.color

import androidx.compose.ui.graphics.Color
import java.util.Locale

fun Color.formatHexString(): String =
    "#%02x%02x%02x".format(
        Locale.ROOT,
        (red * 255).toInt(),
        (green * 255).toInt(),
        (blue * 255).toInt(),
    )

fun Color.formatRgbString(): String =
    "rgb(%d, %d, %d)".format(
        Locale.ROOT,
        (red * 255).toInt(),
        (green * 255).toInt(),
        (blue * 255).toInt(),
    )
