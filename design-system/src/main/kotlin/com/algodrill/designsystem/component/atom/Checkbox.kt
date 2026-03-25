package com.algodrill.designsystem.component.atom

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun Checkbox(
    modifier: Modifier = Modifier,
    checked: Boolean = false,
    enabled: Boolean = true,
    color: Color = FlowTheme.colors.secondary,
    disabledColor: Color = Color.LightGray,
) {
    Checkbox(
        modifier = modifier,
        checked = checked,
        onCheckedChange = null,
        enabled = enabled,
        colors = CheckboxColors(
            checkedCheckmarkColor = if (enabled) color else disabledColor,
            uncheckedCheckmarkColor = color,
            checkedBoxColor = Color.Transparent,
            uncheckedBoxColor = Color.Transparent,
            disabledCheckedBoxColor = Color.Transparent,
            disabledUncheckedBoxColor = Color.Transparent,
            disabledIndeterminateBoxColor = color,
            checkedBorderColor = color,
            uncheckedBorderColor = color,
            disabledBorderColor = disabledColor,
            disabledUncheckedBorderColor = disabledColor,
            disabledIndeterminateBorderColor = color,
        ),
    )
}

@PreviewLightDark
@Composable
private fun CheckboxCheckedEnabledPreview() {
    FlowTheme {
        Checkbox(
            checked = true,
            enabled = true,
        )
    }
}

@PreviewLightDark
@Composable
private fun CheckboxUncheckedEnabledPreview() {
    FlowTheme {
        Checkbox(
            checked = false,
            enabled = true,
        )
    }
}

@PreviewLightDark
@Composable
private fun CheckboxCheckedDisabledPreview() {
    FlowTheme {
        Checkbox(
            checked = true,
            enabled = false,
        )
    }
}

@PreviewLightDark
@Composable
private fun CheckboxUncheckedDisabledPreview() {
    FlowTheme {
        Checkbox(
            checked = false,
            enabled = false,
        )
    }
}
