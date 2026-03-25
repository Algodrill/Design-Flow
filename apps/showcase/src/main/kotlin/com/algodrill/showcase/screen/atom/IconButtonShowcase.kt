package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.IconButton
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.*
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.R
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun IconButtonShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Interactif") {
                var clickCount by remember { mutableIntStateOf(0) }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(
                        imageVector = Icons.Filled.Sun,
                        contentDescription = stringResource(R.string.cd_icon_sun),
                        onClick = { clickCount++ },
                    )
                    Text(
                        text = "Clics : $clickCount",
                        style = FlowTheme.typography.Main.small.regular,
                        color = FlowTheme.colors.onBackground,
                    )
                }
            }
        }
        item {
            ComponentSection(title = "Variantes") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    IconButton(
                        imageVector = Icons.Filled.Sun,
                        contentDescription = stringResource(R.string.cd_icon_sun),
                        onClick = {},
                    )
                    IconButton(
                        imageVector = Icons.Filled.Moon,
                        contentDescription = stringResource(R.string.cd_icon_moon),
                        onClick = {},
                    )
                    IconButton(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = stringResource(R.string.cd_icon_settings),
                        onClick = {},
                    )
                    IconButton(
                        imageVector = Icons.Filled.MagnifyingGlass,
                        contentDescription = stringResource(R.string.cd_icon_search),
                        onClick = {},
                    )
                    IconButton(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.cd_icon_close),
                        onClick = {},
                    )
                }
            }
        }
        item {
            ComponentSection(title = "Désactivé") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    IconButton(
                        imageVector = Icons.Filled.Sun,
                        contentDescription = stringResource(R.string.cd_icon_sun),
                        onClick = {},
                        enabled = false,
                    )
                    IconButton(
                        imageVector = Icons.Filled.Moon,
                        contentDescription = stringResource(R.string.cd_icon_moon),
                        onClick = {},
                        enabled = false,
                    )
                }
            }
        }
    }
}
