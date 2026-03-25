package com.algodrill.designsystem.component.molecule

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.algodrill.designsystem.theme.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Checkbox
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun CheckboxTextView(
    text: String,
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit),
    modifier: Modifier = Modifier,
    textColor: Color = FlowTheme.colors.secondary,
    enabled: Boolean = true,
    contentDescription: String? = null,
) {
    Row(
        modifier = modifier
            .semantics {
                this.contentDescription = contentDescription ?: text
            }
            .clickable {
                onCheckedChange(!checked)
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Checkbox(
            checked = checked,
            enabled = enabled,
        )

        Text(
            text = text,
            color = if (enabled) textColor else Color.LightGray,
        )
    }
}

@PreviewLightDark
@Composable
private fun CheckboxWithTextCheckedEnabledPreview() {
    FlowTheme {
        CheckboxTextView(
            text = "I agree to the terms and conditions",
            checked = true,
            enabled = true,
            onCheckedChange = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun CheckboxWithTextUncheckedEnabledPreview() {
    FlowTheme {
        CheckboxTextView(
            text = "I agree to the terms and conditions",
            checked = false,
            enabled = true,
            onCheckedChange = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun CheckboxWithTextCheckedDisabledPreview() {
    FlowTheme {
        CheckboxTextView(
            text = "I agree to the terms and conditions",
            checked = true,
            enabled = false,
            onCheckedChange = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun CheckboxWithTextUncheckedDisabledPreview() {
    FlowTheme {
        CheckboxTextView(
            text = "I agree to the terms and conditions",
            checked = false,
            enabled = false,
            onCheckedChange = {},
        )
    }
}
