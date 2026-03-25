package com.algodrill.designsystem.component.token.icon.outlined

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.token.icon.Icons

val Icons.Outlined.MagnifyingGlass: ImageVector
    get() {
        if (_MagnifyingGlass != null) {
            return _MagnifyingGlass!!
        }
        _MagnifyingGlass = ImageVector.Builder(
            name = "MagnifyingGlass",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(232.49f, 215.51f)
                lineTo(185f, 168f)
                arcToRelative(92.12f, 92.12f, 0f, isMoreThanHalf = true, isPositiveArc = false, -17f, 17f)
                lineToRelative(47.53f, 47.54f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 17f, -17f)
                close()
                moveTo(44f, 112f)
                arcToRelative(68f, 68f, 0f, isMoreThanHalf = true, isPositiveArc = true, 68f, 68f)
                arcTo(68.07f, 68.07f, 0f, isMoreThanHalf = false, isPositiveArc = true, 44f, 112f)
                close()
            }
        }.build()

        return _MagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlass: ImageVector? = null
