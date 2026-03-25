package com.algodrill.designsystem.component.atom

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.algodrill.designsystem.theme.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun CircularProgress(
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 4.dp,
    color: Color = FlowTheme.colors.primary,
) {
    CircularProgressIndicator(
        modifier = modifier,
        strokeWidth = strokeWidth,
        color = color,
        trackColor = ProgressIndicatorDefaults.circularIndeterminateTrackColor,
        strokeCap = ProgressIndicatorDefaults.CircularIndeterminateStrokeCap,
    )
}

@PreviewLightDark
@Composable
private fun CircularProgressPreview() {
    FlowTheme {
        CircularProgress()
    }
}
