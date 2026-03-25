package com.algodrill.designsystem.component.atom

import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun RadioButton(
    selected: Boolean,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    selectedColor: Color = FlowTheme.colors.secondary,
    unselectedColor: Color = FlowTheme.colors.secondary,
    disabledSelectedColor: Color = Color.LightGray,
    disabledUnselectedColor: Color = Color.LightGray,
    onClick: (() -> Unit)? = null,
) {
    RadioButton(
        modifier = modifier,
        selected = selected,
        onClick = onClick,
        enabled = enabled,
        colors = RadioButtonColors(
            selectedColor = selectedColor,
            unselectedColor = unselectedColor,
            disabledSelectedColor = disabledSelectedColor,
            disabledUnselectedColor = disabledUnselectedColor,
        ),
    )
}

@PreviewLightDark
@Composable
private fun RadioCheckEnabledPreview() {
    FlowTheme {
        RadioButton(
            selected = true,
            onClick = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioUncheckEnabledPreview() {
    FlowTheme {
        RadioButton(
            selected = false,
            onClick = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioCheckDisabledPreview() {
    FlowTheme {
        RadioButton(
            enabled = false,
            selected = true,
            onClick = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioUncheckDisabledPreview() {
    FlowTheme {
        RadioButton(
            enabled = false,
            selected = false,
            onClick = {},
        )
    }
}
