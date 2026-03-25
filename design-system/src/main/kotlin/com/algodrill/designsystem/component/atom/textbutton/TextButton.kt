package com.algodrill.designsystem.component.atom.textbutton

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.textbutton.style.TextButtonStyle
import com.algodrill.designsystem.component.atom.textbutton.style.TextButtonStyleVariants
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun TextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: TextButtonStyle = TextButtonStyleVariants.primary(),
) {
    Text(
        text = text,
        style = style.textStyle,
        color = style.color,
        modifier = modifier
            .clickable(onClick = onClick)
            .padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
    )
}

@PreviewLightDark
@Composable
private fun TextButtonPreviewPrimary() {
    FlowTheme {
        TextButton(text = "See all", onClick = {})
    }
}

@PreviewLightDark
@Composable
private fun TextButtonPreviewSubtle() {
    FlowTheme {
        TextButton(text = "See all", onClick = {}, style = TextButtonStyleVariants.subtle())
    }
}

@PreviewLightDark
@Composable
private fun TextButtonPreviewDestructive() {
    FlowTheme {
        TextButton(text = "Delete", onClick = {}, style = TextButtonStyleVariants.destructive())
    }
}
