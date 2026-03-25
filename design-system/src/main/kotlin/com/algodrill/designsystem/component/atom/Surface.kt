package com.algodrill.designsystem.component.atom

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun Surface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(FlowTheme.radius.xl),
    shadowElevation: Dp = FlowTheme.elevation.none,
    color: Color = FlowTheme.colors.surface,
    contentColor: Color = FlowTheme.colors.onSurface,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalContentColor provides contentColor) {
        Box(
            modifier = modifier
                .clip(shape)
                .background(
                    color = color,
                    shape = shape,
                )
                .shadow(elevation = shadowElevation),
        ) {
            content()
        }
    }
}
