package com.algodrill.designsystem.component.token.icon.outlined

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.token.icon.Icons

val Icons.Outlined.MapPin: ImageVector
    get() {
        if (_MapPin != null) {
            return _MapPin!!
        }
        _MapPin = ImageVector.Builder(
            name = "MapPin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(128f, 60f)
                arcToRelative(44f, 44f, 0f, isMoreThanHalf = true, isPositiveArc = false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, isMoreThanHalf = false, isPositiveArc = false, 128f, 60f)
                close()
                moveTo(128f, 124f)
                arcToRelative(20f, 20f, 0f, isMoreThanHalf = true, isPositiveArc = true, 20f, -20f)
                arcTo(20f, 20f, 0f, isMoreThanHalf = false, isPositiveArc = true, 128f, 124f)
                close()
                moveTo(128f, 12f)
                arcToRelative(92.1f, 92.1f, 0f, isMoreThanHalf = false, isPositiveArc = false, -92f, 92f)
                curveToRelative(0f, 77.36f, 81.64f, 135.4f, 85.12f, 137.83f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 13.76f, 0f)
                arcToRelative(259f, 259f, 0f, isMoreThanHalf = false, isPositiveArc = false, 42.18f, -39f)
                curveTo(205.15f, 170.57f, 220f, 136.37f, 220f, 104f)
                arcTo(92.1f, 92.1f, 0f, isMoreThanHalf = false, isPositiveArc = false, 128f, 12f)
                close()
                moveTo(159.3f, 186.71f)
                arcTo(249.35f, 249.35f, 0f, isMoreThanHalf = false, isPositiveArc = true, 128f, 216.89f)
                arcToRelative(249.35f, 249.35f, 0f, isMoreThanHalf = false, isPositiveArc = true, -31.3f, -30.18f)
                curveTo(80f, 167.37f, 60f, 137.31f, 60f, 104f)
                arcToRelative(68f, 68f, 0f, isMoreThanHalf = false, isPositiveArc = true, 136f, 0f)
                curveTo(196f, 137.31f, 176f, 167.37f, 159.3f, 186.71f)
                close()
            }
        }.build()

        return _MapPin!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin: ImageVector? = null
