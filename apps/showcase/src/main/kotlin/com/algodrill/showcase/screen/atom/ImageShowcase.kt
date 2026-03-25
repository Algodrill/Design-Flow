package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Image
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun ImageShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Painter (default)") {
                Image(
                    painter = ColorPainter(FlowTheme.colors.primary),
                    contentDescription = "Sample image",
                    modifier = Modifier.size(80.dp),
                )
            }
        }
        item {
            ComponentSection(title = "Tailles differentes") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Image(
                        painter = ColorPainter(FlowTheme.colors.primary),
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                    )
                    Image(
                        painter = ColorPainter(FlowTheme.colors.primary),
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                    )
                    Image(
                        painter = ColorPainter(FlowTheme.colors.primary),
                        contentDescription = null,
                        modifier = Modifier.size(96.dp),
                    )
                }
            }
        }
        item {
            ComponentSection(title = "Avec ColorFilter") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Image(
                        painter = ColorPainter(FlowTheme.colors.primary),
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                    )
                    Image(
                        painter = ColorPainter(FlowTheme.colors.primary),
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        alpha = 0.5f,
                    )
                    Image(
                        painter = ColorPainter(FlowTheme.colors.primary),
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        colorFilter = ColorFilter.tint(
                            color = Color.Gray,
                            blendMode = androidx.compose.ui.graphics.BlendMode.Saturation,
                        ),
                    )
                }
            }
        }
    }
}
