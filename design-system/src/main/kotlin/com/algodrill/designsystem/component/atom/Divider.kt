package com.algodrill.designsystem.component.atom

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.algodrill.designsystem.theme.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun Divider(
    modifier: Modifier = Modifier,
    color: Color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.low),
    thickness: Dp = 1.dp,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(thickness)
            .background(color),
    )
}

@PreviewLightDark
@Composable
private fun DividerPreview() {
    FlowTheme {
        Divider()
    }
}
