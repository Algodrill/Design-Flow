package com.algodrill.designsystem.component.organism

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.algodrill.designsystem.theme.PreviewDevices
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.component.atom.button.Button
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun ErrorView(
    title: String,
    message: String,
    retryText: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(FlowTheme.space.m),
        ) {
            Text(
                text = title,
                style = FlowTheme.typography.Main.medium.extraBold,
            )
            Text(
                text = message,
                style = FlowTheme.typography.Main.small.regular,
                color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.elevated),
            )
            Button(
                text = retryText,
                onClick = onRetry,
            )
        }
    }
}

@PreviewLightDark
@PreviewDevices
@Composable
private fun ErrorViewPreview() {
    FlowTheme {
        ErrorView(
            title = "Something went wrong",
            message = "Please try again later",
            retryText = "Retry",
            onRetry = {},
        )
    }
}
