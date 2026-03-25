package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.button.Button
import com.algodrill.designsystem.component.atom.button.style.ButtonStyleVariants
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun ButtonShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Default") {
                Button(
                    text = "Primary Button",
                    onClick = {},
                )
            }
        }
        item {
            ComponentSection(title = "Secondary") {
                Button(
                    text = "Secondary Button",
                    onClick = {},
                    style = ButtonStyleVariants.secondary(),
                )
            }
        }
        item {
            ComponentSection(title = "Disabled") {
                Button(
                    text = "Disabled Button",
                    onClick = {},
                    enabled = false,
                )
            }
        }
        item {
            ComponentSection(title = "Full width") {
                Button(
                    text = "Full Width Button",
                    onClick = {},
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}
