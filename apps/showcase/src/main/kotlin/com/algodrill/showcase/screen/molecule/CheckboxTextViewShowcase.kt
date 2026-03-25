package com.algodrill.showcase.screen.molecule

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.molecule.CheckboxTextView
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun CheckboxTextViewShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Interactif") {
                var checked by remember { mutableStateOf(false) }
                CheckboxTextView(
                    text = "J'accepte les conditions generales",
                    checked = checked,
                    onCheckedChange = { checked = it },
                )
            }
        }
        item {
            ComponentSection(title = "Coche + Enabled") {
                CheckboxTextView(
                    text = "Option activee",
                    checked = true,
                    onCheckedChange = {},
                )
            }
        }
        item {
            ComponentSection(title = "Decoche + Enabled") {
                CheckboxTextView(
                    text = "Option desactivee",
                    checked = false,
                    onCheckedChange = {},
                )
            }
        }
        item {
            ComponentSection(title = "Coche + Disabled") {
                CheckboxTextView(
                    text = "Option verrouillee (coche)",
                    checked = true,
                    enabled = false,
                    onCheckedChange = {},
                )
            }
        }
        item {
            ComponentSection(title = "Decoche + Disabled") {
                CheckboxTextView(
                    text = "Option verrouillee (decoche)",
                    checked = false,
                    enabled = false,
                    onCheckedChange = {},
                )
            }
        }
    }
}
