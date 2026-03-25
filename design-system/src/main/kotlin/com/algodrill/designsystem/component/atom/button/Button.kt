package com.algodrill.designsystem.component.atom.button

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.button.style.ButtonStyle
import com.algodrill.designsystem.component.atom.button.style.ButtonStyleVariants
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun Button(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: ButtonStyle = ButtonStyleVariants.primary(),
) {
    val alpha = if (enabled) 1f else FlowTheme.opacity.medium

    Surface(
        modifier = modifier
            .then(
                if (enabled) Modifier.clickable(onClick = onClick) else Modifier,
            ),
        shape = style.shape,
        color = style.containerColor.copy(alpha = style.containerColor.alpha * alpha),
        contentColor = style.contentColor,
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = FlowTheme.space.m),
        ) {
            Text(
                text = text,
                style = style.textStyle,
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ButtonPrimaryPreview() {
    FlowTheme {
        Button(
            text = "Button",
            onClick = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun ButtonSecondaryPreview() {
    FlowTheme {
        Button(
            text = "Button",
            style = ButtonStyleVariants.secondary(),
            onClick = {},
        )
    }
}
