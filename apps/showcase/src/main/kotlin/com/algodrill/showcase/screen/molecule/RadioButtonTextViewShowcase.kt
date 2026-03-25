package com.algodrill.showcase.screen.molecule

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.molecule.RadioButtonTextView
import com.algodrill.showcase.screen.common.ComponentSection

private val options = listOf("Option A", "Option B", "Option C")

@Composable
fun RadioButtonTextViewShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Interactif - Selection unique") {
                var selectedIndex by remember { mutableIntStateOf(0) }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    options.forEachIndexed { index, option ->
                        RadioButtonTextView(
                            text = option,
                            selected = selectedIndex == index,
                            onSelectedChange = { selectedIndex = index },
                        )
                    }
                }
            }
        }
        item {
            ComponentSection(title = "Selectionne + Enabled") {
                RadioButtonTextView(
                    text = "Choix selectionne",
                    selected = true,
                    onSelectedChange = {},
                )
            }
        }
        item {
            ComponentSection(title = "Non selectionne + Enabled") {
                RadioButtonTextView(
                    text = "Choix non selectionne",
                    selected = false,
                    onSelectedChange = {},
                )
            }
        }
        item {
            ComponentSection(title = "Selectionne + Disabled") {
                RadioButtonTextView(
                    text = "Choix verrouille (selectionne)",
                    selected = true,
                    enabled = false,
                    onSelectedChange = {},
                )
            }
        }
        item {
            ComponentSection(title = "Non selectionne + Disabled") {
                RadioButtonTextView(
                    text = "Choix verrouille (non selectionne)",
                    selected = false,
                    enabled = false,
                    onSelectedChange = {},
                )
            }
        }
    }
}
