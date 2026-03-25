package com.algodrill.designsystem.component.token.icon.filled

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.token.icon.Icons

val Icons.Filled.Moon: ImageVector
    get() {
        if (_Moon != null) {
            return _Moon!!
        }
        _Moon = ImageVector.Builder(
            name = "Moon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(235.54f, 150.21f)
                arcToRelative(104.84f, 104.84f, 0f, isMoreThanHalf = false, isPositiveArc = true, -37f, 52.91f)
                arcTo(104f, 104f, 0f, isMoreThanHalf = false, isPositiveArc = true, 32f, 120f)
                arcTo(103.09f, 103.09f, 0f, isMoreThanHalf = false, isPositiveArc = true, 52.88f, 57.48f)
                arcToRelative(104.84f, 104.84f, 0f, isMoreThanHalf = false, isPositiveArc = true, 52.91f, -37f)
                arcToRelative(8f, 8f, 0f, isMoreThanHalf = false, isPositiveArc = true, 10f, 10f)
                arcToRelative(88.08f, 88.08f, 0f, isMoreThanHalf = false, isPositiveArc = false, 109.8f, 109.8f)
                arcToRelative(8f, 8f, 0f, isMoreThanHalf = false, isPositiveArc = true, 10f, 10f)
                close()
            }
        }.build()

        return _Moon!!
    }

@Suppress("ObjectPropertyName")
private var _Moon: ImageVector? = null
