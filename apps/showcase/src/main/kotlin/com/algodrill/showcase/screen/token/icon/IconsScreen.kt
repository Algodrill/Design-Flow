package com.algodrill.showcase.screen.token.icon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Icon
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.card.Card
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.ArrowLeft
import com.algodrill.designsystem.component.token.icon.filled.Close
import com.algodrill.designsystem.component.token.icon.filled.MagnifyingGlass
import com.algodrill.designsystem.component.token.icon.filled.MapPin
import com.algodrill.designsystem.component.token.icon.filled.Moon
import com.algodrill.designsystem.component.token.icon.filled.Settings
import com.algodrill.designsystem.component.token.icon.filled.Sun
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.component.token.icon.outlined.Close
import com.algodrill.designsystem.component.token.icon.outlined.MagnifyingGlass
import com.algodrill.designsystem.component.token.icon.outlined.MapPin
import com.algodrill.designsystem.component.token.icon.outlined.Moon
import com.algodrill.designsystem.component.token.icon.outlined.Settings
import com.algodrill.designsystem.component.token.icon.outlined.Sun
import com.algodrill.designsystem.theme.FlowTheme

private data class IconSample(
    val name: String,
    val filled: ImageVector,
    val outlined: ImageVector,
)

@Composable
fun IconsScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        IconSample("ArrowLeft", Icons.Filled.ArrowLeft, Icons.Outlined.ArrowLeft),
        IconSample("Close", Icons.Filled.Close, Icons.Outlined.Close),
        IconSample("MagnifyingGlass", Icons.Filled.MagnifyingGlass, Icons.Outlined.MagnifyingGlass),
        IconSample("MapPin", Icons.Filled.MapPin, Icons.Outlined.MapPin),
        IconSample("Moon", Icons.Filled.Moon, Icons.Outlined.Moon),
        IconSample("Settings", Icons.Filled.Settings, Icons.Outlined.Settings),
        IconSample("Sun", Icons.Filled.Sun, Icons.Outlined.Sun),
    )

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(16.dp),
    ) {
        items(items) { sample ->
            Card(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Icon(
                        imageVector = sample.filled,
                        contentDescription = "${sample.name} filled",
                        modifier = Modifier.size(24.dp),
                        tint = FlowTheme.colors.onPrimaryContainer,
                    )
                    Icon(
                        imageVector = sample.outlined,
                        contentDescription = "${sample.name} outlined",
                        modifier = Modifier.size(24.dp),
                        tint = FlowTheme.colors.onPrimaryContainer,
                    )
                    Column {
                        Text(
                            text = sample.name,
                            style = FlowTheme.typography.Main.xSmall.semiBold,
                            color = FlowTheme.colors.onPrimaryContainer,
                        )
                        Text(
                            text = "Filled · Outlined",
                            style = FlowTheme.typography.Main.xxSmall.medium,
                            color = FlowTheme.colors.onPrimaryContainer,
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.navigationBarsPadding())
        }
    }
}

@Preview
@Composable
private fun IconsScreenPreview() {
    FlowTheme {
        IconsScreen()
    }
}
