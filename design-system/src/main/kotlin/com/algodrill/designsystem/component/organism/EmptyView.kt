package com.algodrill.designsystem.component.organism

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.algodrill.designsystem.theme.PreviewDevices
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun EmptyView(
    message: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = message,
            style = FlowTheme.typography.Main.small.regular,
            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.elevated),
        )
    }
}

@PreviewDevices
@Composable
private fun EmptyViewPreview() {
    FlowTheme {
        EmptyView(message = "No results found")
    }
}
