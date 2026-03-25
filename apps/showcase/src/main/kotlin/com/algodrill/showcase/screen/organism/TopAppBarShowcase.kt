package com.algodrill.showcase.screen.organism

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.IconButton
import com.algodrill.designsystem.component.organism.TopAppBar
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.Moon
import com.algodrill.designsystem.component.token.icon.filled.Settings
import com.algodrill.designsystem.component.token.icon.filled.Sun
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.R
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun TopAppBarShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        item {
            ComponentSection(title = "Avec navigation") {
                TopAppBar(
                    title = "Mon écran",
                    isNavigateUpEnabled = true,
                    containerColor = FlowTheme.colors.surface,
                    titleContentColor = FlowTheme.colors.onSurface,
                    navigationIconContentColor = FlowTheme.colors.onSurface,
                    onNavigationUpAction = {},
                )
            }
        }
        item {
            ComponentSection(title = "Sans navigation") {
                TopAppBar(
                    title = "Accueil",
                    isNavigateUpEnabled = false,
                    containerColor = FlowTheme.colors.surface,
                    titleContentColor = FlowTheme.colors.onSurface,
                )
            }
        }
        item {
            ComponentSection(title = "Avec actions") {
                TopAppBar(
                    title = "Paramètres",
                    isNavigateUpEnabled = true,
                    containerColor = FlowTheme.colors.surface,
                    titleContentColor = FlowTheme.colors.onSurface,
                    navigationIconContentColor = FlowTheme.colors.onSurface,
                    actionIconContentColor = FlowTheme.colors.onSurface,
                    onNavigationUpAction = {},
                    actions = {
                        IconButton(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = stringResource(R.string.cd_icon_settings),
                            onClick = {},
                        )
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
                    },
                )
            }
        }
        item {
            ComponentSection(title = "Couleurs personnalisées") {
                TopAppBar(
                    title = "Primary",
                    isNavigateUpEnabled = true,
                    containerColor = FlowTheme.colors.primaryContainer,
                    titleContentColor = FlowTheme.colors.onPrimaryContainer,
                    navigationIconContentColor = FlowTheme.colors.onPrimaryContainer,
                    onNavigationUpAction = {},
                )
            }
        }
    }
}
