package com.algodrill.designsystem.component.atom.chip

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.chip.style.ChipStyle
import com.algodrill.designsystem.component.atom.chip.style.ChipStyleVariants
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.designsystem.theme.PreviewLightDark

@Composable
fun FilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: ChipStyle = ChipStyleVariants.filled(),
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selected) style.selectedColor else style.unselectedColor,
        animationSpec = tween(
            durationMillis = Motion.MEDIUM,
            easing = FlowTheme.motion.easingEmphasized,
        ),
        label = "chip-bg",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) style.selectedContentColor else style.unselectedContentColor,
        animationSpec = tween(
            durationMillis = Motion.MEDIUM,
            easing = FlowTheme.motion.easingEmphasized,
        ),
        label = "chip-text",
    )

    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = style.shape,
        color = backgroundColor,
        contentColor = contentColor,
    ) {
        Text(
            text = "$text ${if (selected) "\u25B2" else "\u25BC"}",
            style = style.textStyle,
            modifier = Modifier.padding(horizontal = FlowTheme.space.m, vertical = FlowTheme.space.s),
        )
    }
}

@PreviewLightDark
@Composable
private fun FilterChipPreviewUnselected() {
    FlowTheme {
        FilterChip(
            text = "Genre",
            selected = false,
            onClick = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun FilterChipPreviewSelected() {
    FlowTheme {
        FilterChip(
            text = "Genre",
            selected = true,
            onClick = {},
        )
    }
}
