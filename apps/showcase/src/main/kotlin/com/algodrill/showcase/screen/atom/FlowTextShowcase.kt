package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun FlowTextShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Extra Bold") {
                Text(
                    text = "The quick brown fox",
                    style = FlowTheme.typography.Main.large.extraBold,
                    color = FlowTheme.colors.onBackground,
                )
            }
        }
        item {
            ComponentSection(title = "Bold") {
                Text(
                    text = "The quick brown fox",
                    style = FlowTheme.typography.Main.large.bold,
                    color = FlowTheme.colors.onBackground,
                )
            }
        }
        item {
            ComponentSection(title = "SemiBold") {
                Text(
                    text = "The quick brown fox",
                    style = FlowTheme.typography.Main.large.semiBold,
                    color = FlowTheme.colors.onBackground,
                )
            }
        }
        item {
            ComponentSection(title = "Medium") {
                Text(
                    text = "The quick brown fox",
                    style = FlowTheme.typography.Main.large.medium,
                    color = FlowTheme.colors.onBackground,
                )
            }
        }
        item {
            ComponentSection(title = "Regular") {
                Text(
                    text = "The quick brown fox",
                    style = FlowTheme.typography.Main.large.regular,
                    color = FlowTheme.colors.onBackground,
                )
            }
        }
        item {
            ComponentSection(title = "Overflow (maxLines = 1)") {
                Text(
                    text = "This is a very long text that should be truncated when it exceeds one line in the display",
                    style = FlowTheme.typography.Main.medium.regular,
                    color = FlowTheme.colors.onBackground,
                    maxLines = 1,
                )
            }
        }
    }
}
