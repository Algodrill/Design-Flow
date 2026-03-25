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
import com.algodrill.designsystem.component.atom.RadioButton
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun RadioButtonTextView(
    text: String,
    selected: Boolean,
    onSelectedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    textColor: Color = FlowTheme.colors.secondary,
    contentDescription: String? = null,
) {
    Row(
        modifier = modifier
            .semantics {
                this.contentDescription = contentDescription ?: text
            }
            .clickable {
                onSelectedChange(!selected)
            },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        RadioButton(
            selected = selected,
            enabled = enabled,
            onClick = null,
        )

        Text(
            text = text,
            color = if (enabled) textColor else Color.LightGray,
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioButtonWithTextSelectedEnabledPreview() {
    FlowTheme {
        RadioButtonTextView(
            text = "I agree to the terms and conditions",
            selected = true,
            enabled = true,
            onSelectedChange = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioButtonWithTextUnselectedEnabledPreview() {
    FlowTheme {
        RadioButtonTextView(
            text = "I agree to the terms and conditions",
            selected = false,
            enabled = true,
            onSelectedChange = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioButtonWithTextSelectedDisabledPreview() {
    FlowTheme {
        RadioButtonTextView(
            text = "I agree to the terms and conditions",
            selected = true,
            enabled = false,
            onSelectedChange = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioButtonWithTextUnselectedDisabledPreview() {
    FlowTheme {
        RadioButtonTextView(
            text = "I agree to the terms and conditions",
            selected = false,
            enabled = false,
            onSelectedChange = {},
        )
    }
}
