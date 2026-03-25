package com.algodrill.showcase.screen.token.color

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun SampleColorItem(
    color: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .border(
                width = 1.dp,
                color = FlowTheme.colors.primary,
            )
            .height(40.dp)
            .fillMaxWidth(),
        color = color,
        content = {},
    )
}

@Preview
@Composable
private fun SampleColorItemPreview() {
    Surface {
        SampleColorItem(color = Color.Red)
    }
}