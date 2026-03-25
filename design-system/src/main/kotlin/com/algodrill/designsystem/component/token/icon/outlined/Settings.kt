package com.algodrill.designsystem.component.token.icon.outlined

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.token.icon.Icons

val Icons.Outlined.Settings: ImageVector
    get() {
        if (_Settings != null) {
            return _Settings!!
        }
        _Settings = ImageVector.Builder(
            name = "GearSixBold",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(128f, 76f)
                arcToRelative(52f, 52f, 0f, isMoreThanHalf = true, isPositiveArc = false, 52f, 52f)
                arcTo(52.06f, 52.06f, 0f, isMoreThanHalf = false, isPositiveArc = false, 128f, 76f)
                close()
                moveTo(128f, 156f)
                arcToRelative(28f, 28f, 0f, isMoreThanHalf = true, isPositiveArc = true, 28f, -28f)
                arcTo(28f, 28f, 0f, isMoreThanHalf = false, isPositiveArc = true, 128f, 156f)
                close()
                moveTo(241.86f, 106.43f)
                arcTo(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 236f, 98.34f)
                lineTo(208.21f, 82.49f)
                lineToRelative(-0.11f, -31.31f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -4.25f, -9.12f)
                arcToRelative(116f, 116f, 0f, isMoreThanHalf = false, isPositiveArc = false, -38f, -21.41f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -9.68f, 0.89f)
                lineTo(128f, 37.27f)
                lineTo(99.83f, 21.53f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -9.7f, -0.9f)
                arcToRelative(116.06f, 116.06f, 0f, isMoreThanHalf = false, isPositiveArc = false, -38f, 21.47f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -4.24f, 9.1f)
                lineToRelative(-0.14f, 31.34f)
                lineTo(20f, 98.35f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -5.85f, 8.11f)
                arcToRelative(110.7f, 110.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, 0f, 43.11f)
                arcTo(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 20f, 157.66f)
                lineToRelative(27.82f, 15.85f)
                lineToRelative(0.11f, 31.31f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 4.25f, 9.12f)
                arcToRelative(116f, 116f, 0f, isMoreThanHalf = false, isPositiveArc = false, 38f, 21.41f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 9.68f, -0.89f)
                lineTo(128f, 218.73f)
                lineToRelative(28.14f, 15.74f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 9.7f, 0.9f)
                arcToRelative(116.06f, 116.06f, 0f, isMoreThanHalf = false, isPositiveArc = false, 38f, -21.47f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 4.24f, -9.1f)
                lineToRelative(0.14f, -31.34f)
                lineToRelative(27.81f, -15.81f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 5.85f, -8.11f)
                arcTo(110.7f, 110.7f, 0f, isMoreThanHalf = false, isPositiveArc = false, 241.86f, 106.43f)
                close()
                moveTo(219.23f, 139.61f)
                lineTo(192.35f, 154.89f)
                arcToRelative(11.94f, 11.94f, 0f, isMoreThanHalf = false, isPositiveArc = false, -4.55f, 4.59f)
                curveToRelative(-0.54f, 1f, -1.11f, 1.93f, -1.7f, 2.88f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -1.83f, 6.31f)
                lineTo(184.13f, 199f)
                arcToRelative(91.83f, 91.83f, 0f, isMoreThanHalf = false, isPositiveArc = true, -21.07f, 11.87f)
                lineToRelative(-27.15f, -15.19f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -5.86f, -1.53f)
                horizontalLineToRelative(-0.29f)
                curveToRelative(-1.14f, 0f, -2.3f, 0f, -3.44f, 0f)
                arcToRelative(12.08f, 12.08f, 0f, isMoreThanHalf = false, isPositiveArc = false, -6.14f, 1.51f)
                lineTo(93f, 210.82f)
                arcTo(92.27f, 92.27f, 0f, isMoreThanHalf = false, isPositiveArc = true, 71.88f, 199f)
                lineToRelative(-0.11f, -30.24f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, -1.83f, -6.32f)
                curveToRelative(-0.58f, -0.94f, -1.16f, -1.91f, -1.7f, -2.88f)
                arcTo(11.92f, 11.92f, 0f, isMoreThanHalf = false, isPositiveArc = false, 63.7f, 155f)
                lineTo(36.8f, 139.63f)
                arcToRelative(86.53f, 86.53f, 0f, isMoreThanHalf = false, isPositiveArc = true, 0f, -23.24f)
                lineToRelative(26.88f, -15.28f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 4.55f, -4.58f)
                curveToRelative(0.54f, -1f, 1.11f, -1.94f, 1.7f, -2.89f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 1.83f, -6.31f)
                lineTo(71.87f, 57f)
                arcTo(91.83f, 91.83f, 0f, isMoreThanHalf = false, isPositiveArc = true, 92.94f, 45.17f)
                lineToRelative(27.15f, 15.19f)
                arcToRelative(11.92f, 11.92f, 0f, isMoreThanHalf = false, isPositiveArc = false, 6.15f, 1.52f)
                curveToRelative(1.14f, 0f, 2.3f, 0f, 3.44f, 0f)
                arcToRelative(12.08f, 12.08f, 0f, isMoreThanHalf = false, isPositiveArc = false, 6.14f, -1.51f)
                lineTo(163f, 45.18f)
                arcTo(92.27f, 92.27f, 0f, isMoreThanHalf = false, isPositiveArc = true, 184.12f, 57f)
                lineToRelative(0.11f, 30.24f)
                arcToRelative(12f, 12f, 0f, isMoreThanHalf = false, isPositiveArc = false, 1.83f, 6.32f)
                curveToRelative(0.58f, 0.94f, 1.16f, 1.91f, 1.7f, 2.88f)
                arcTo(11.92f, 11.92f, 0f, isMoreThanHalf = false, isPositiveArc = false, 192.3f, 101f)
                lineToRelative(26.9f, 15.33f)
                arcTo(86.53f, 86.53f, 0f, isMoreThanHalf = false, isPositiveArc = true, 219.23f, 139.61f)
                close()
            }
        }.build()

        return _Settings!!
    }

@Suppress("ObjectPropertyName")
private var _Settings: ImageVector? = null
