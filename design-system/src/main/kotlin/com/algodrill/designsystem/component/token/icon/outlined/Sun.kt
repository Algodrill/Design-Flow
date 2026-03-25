package com.algodrill.designsystem.component.token.icon.outlined

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.token.icon.Icons

val Icons.Outlined.Sun: ImageVector
    get() {
        if (_Sun != null) {
            return _Sun!!
        }
        _Sun = ImageVector.Builder(
            name = "Sun",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(116f, 36f)
                lineTo(116f, 20f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = true, 24f, 0f)
                lineTo(140f, 36f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = true, -24f, 0f)
                close()
                moveTo(196f, 128f)
                arcToRelative(68f, 68f, 0f, isMoreThanHalf = true, isPositiveArc = true, -68f, -68f)
                arcTo(68.07f, 68.07f, 0f, isMoreThanHalf = false, isPositiveArc = true, 196f, 128f)
                close()
                moveTo(172f, 128f)
                arcToRelative(44f, 44f, 0f, isMoreThanHalf = true, isPositiveArc = false, -44f, 44f)
                arcTo(44.05f, 44.05f, 0f, isMoreThanHalf = false, isPositiveArc = false, 172f, 128f)
                close()
                moveTo(51.51f, 68.49f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = true, isPositiveArc = false, 17f, -17f)
                lineToRelative(-12f, -12f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -17f, 17f)
                close()
                moveTo(51.51f, 187.49f)
                lineTo(39.51f, 199.49f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 17f, 17f)
                lineToRelative(12f, -12f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = true, isPositiveArc = false, -17f, -17f)
                close()
                moveTo(196f, 72f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 8.49f, -3.51f)
                lineToRelative(12f, -12f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -17f, -17f)
                lineToRelative(-12f, 12f)
                arcTo(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 196f, 72f)
                close()
                moveTo(204.49f, 187.51f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -17f, 17f)
                lineToRelative(12f, 12f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 17f, -17f)
                close()
                moveTo(48f, 128f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -12f, -12f)
                lineTo(20f, 116f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0f, 24f)
                lineTo(36f, 140f)
                arcTo(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 48f, 128f)
                close()
                moveTo(128f, 208f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -12f, 12f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 24f, 0f)
                lineTo(140f, 220f)
                arcTo(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 128f, 208f)
                close()
                moveTo(236f, 116f)
                lineTo(220f, 116f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0f, 24f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0f, -24f)
                close()
            }
        }.build()

        return _Sun!!
    }

@Suppress("ObjectPropertyName")
private var _Sun: ImageVector? = null
