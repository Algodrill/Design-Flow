package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.RadioButton
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun RadioButtonShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Enabled") {
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    RadioButton(selected = true)
                    RadioButton(selected = false)
                }
            }
        }
        item {
            ComponentSection(title = "Disabled") {
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    RadioButton(selected = true, enabled = false)
                    RadioButton(selected = false, enabled = false)
                }
            }
        }
    }
}
