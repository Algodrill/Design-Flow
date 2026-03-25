package com.algodrill.showcase.screen.organism

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Tab
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.organism.PrimaryTabRow
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun PrimaryTabRowShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        item {
            ComponentSection(title = "2 onglets") {
                var selected by remember { mutableIntStateOf(0) }
                PrimaryTabRow(selectedTabIndex = selected) {
                    Tab(
                        selected = selected == 0,
                        onClick = { selected = 0 },
                        text = { Text(text = "Premier") },
                    )
                    Tab(
                        selected = selected == 1,
                        onClick = { selected = 1 },
                        text = { Text(text = "Second") },
                    )
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    color = FlowTheme.colors.surface,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Contenu de l'onglet ${selected + 1}",
                            style = FlowTheme.typography.Main.small.regular,
                            color = FlowTheme.colors.onSurface,
                        )
                    }
                }
            }
        }
        item {
            ComponentSection(title = "3 onglets") {
                val tabs = listOf("Photos", "Videos", "Audio")
                var selected by remember { mutableIntStateOf(0) }
                PrimaryTabRow(selectedTabIndex = selected) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selected == index,
                            onClick = { selected = index },
                            text = { Text(text = title) },
                        )
                    }
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    color = FlowTheme.colors.surface,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Section : ${tabs[selected]}",
                            style = FlowTheme.typography.Main.small.regular,
                            color = FlowTheme.colors.onSurface,
                        )
                    }
                }
            }
        }
        item {
            ComponentSection(title = "Couleurs personnalisees") {
                var selected by remember { mutableIntStateOf(0) }
                PrimaryTabRow(
                    selectedTabIndex = selected,
                    containerColor = FlowTheme.colors.primaryContainer,
                    contentColor = FlowTheme.colors.onPrimaryContainer,
                ) {
                    Tab(
                        selected = selected == 0,
                        onClick = { selected = 0 },
                        text = { Text(text = "Tab A") },
                    )
                    Tab(
                        selected = selected == 1,
                        onClick = { selected = 1 },
                        text = { Text(text = "Tab B") },
                    )
                }
            }
        }
    }
}
