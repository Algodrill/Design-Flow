package com.algodrill.designsystem.component.token.icon.outlined

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.token.icon.Icons

val Icons.Outlined.Moon: ImageVector
    get() {
        if (_Moon != null) {
            return _Moon!!
        }
        _Moon = ImageVector.Builder(
            name = "Moon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(236.37f, 139.4f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -12f, -3f)
                arcTo(84.07f, 84.07f, 0f, isMoreThanHalf = false, isPositiveArc = true, 119.6f, 31.59f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -15f, -15f)
                arcTo(108.86f, 108.86f, 0f, isMoreThanHalf = false, isPositiveArc = false, 49.69f, 55.07f)
                arcTo(108f, 108f, 0f, isMoreThanHalf = false, isPositiveArc = false, 136f, 228f)
                arcToRelative(107.09f, 107.09f, 0f, isMoreThanHalf = false, isPositiveArc = false, 64.93f, -21.69f)
                arcToRelative(108.86f, 108.86f, 0f, isMoreThanHalf = false, isPositiveArc = false, 38.44f, -54.94f)
                arcTo(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 236.37f, 139.4f)
                close()
                moveTo(186.49f, 187.14f)
                arcTo(84f, 84f, 0f, isMoreThanHalf = false, isPositiveArc = true, 68.86f, 69.51f)
                arcTo(84.93f, 84.93f, 0f, isMoreThanHalf = false, isPositiveArc = true, 92.27f, 48.29f)
                quadTo(92f, 52.13f, 92f, 56f)
                arcTo(108.12f, 108.12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 200f, 164f)
                quadToRelative(3.87f, 0f, 7.71f, -0.27f)
                arcTo(84.79f, 84.79f, 0f, isMoreThanHalf = false, isPositiveArc = true, 186.49f, 187.14f)
                close()
            }
        }.build()

        return _Moon!!
    }

@Suppress("ObjectPropertyName")
private var _Moon: ImageVector? = null
