package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun SurfaceShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Default") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Surface par defaut",
                            style = FlowTheme.typography.Main.small.regular,
                        )
                    }
                }
            }
        }
        item {
            ComponentSection(title = "Elevation") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    // tonalElevation and shadowElevation not supported by design-system Surface
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Surface avec elevation",
                            style = FlowTheme.typography.Main.small.regular,
                        )
                    }
                }
            }
        }
        item {
            ComponentSection(title = "Couleur personnalisee") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    color = FlowTheme.colors.primaryContainer,
                    contentColor = FlowTheme.colors.onPrimaryContainer,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "Surface primary container",
                            style = FlowTheme.typography.Main.small.regular,
                        )
                    }
                }
            }
        }
    }
}
