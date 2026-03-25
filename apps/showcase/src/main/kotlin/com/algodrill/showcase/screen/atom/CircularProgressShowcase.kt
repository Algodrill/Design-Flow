package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.CircularProgress
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun CircularProgressShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Default") {
                CircularProgress()
            }
        }
        item {
            ComponentSection(title = "Tailles") {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                ) {
                    CircularProgress(modifier = Modifier.size(24.dp), strokeWidth = 2.dp)
                    CircularProgress(modifier = Modifier.size(40.dp))
                    CircularProgress(modifier = Modifier.size(56.dp), strokeWidth = 6.dp)
                }
            }
        }
        item {
            ComponentSection(title = "Couleurs") {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                ) {
                    CircularProgress(color = FlowTheme.colors.primary)
                    CircularProgress(color = FlowTheme.colors.secondary)
                    CircularProgress(color = FlowTheme.colors.tertiary)
                    CircularProgress(color = FlowTheme.colors.error)
                }
            }
        }
    }
}
