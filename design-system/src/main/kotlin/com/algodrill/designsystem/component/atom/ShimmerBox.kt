package com.algodrill.designsystem.component.atom

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import com.algodrill.designsystem.theme.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.shimmer.shimmer
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(FlowTheme.radius.xs),
) {
    Box(
        modifier = modifier
            .clip(shape)
            .shimmer(),
    )
}

@PreviewLightDark
@Composable
private fun ShimmerBoxPreview() {
    FlowTheme {
        ShimmerBox(modifier = Modifier.size(56.dp))
    }
}
