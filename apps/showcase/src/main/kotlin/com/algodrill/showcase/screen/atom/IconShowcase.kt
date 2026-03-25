package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Icon
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.Close
import com.algodrill.designsystem.component.token.icon.filled.MagnifyingGlass
import com.algodrill.designsystem.component.token.icon.filled.MapPin
import com.algodrill.designsystem.component.token.icon.filled.Moon
import com.algodrill.designsystem.component.token.icon.filled.Settings
import com.algodrill.designsystem.component.token.icon.filled.Sun
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.component.token.icon.outlined.MagnifyingGlass
import com.algodrill.designsystem.component.token.icon.outlined.Moon
import com.algodrill.designsystem.component.token.icon.outlined.Sun
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun IconShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Filled") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(imageVector = Icons.Filled.Sun, contentDescription = "Soleil", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Filled.Moon, contentDescription = "Lune", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Filled.Settings, contentDescription = "Paramètres", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Filled.MagnifyingGlass, contentDescription = "Recherche", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Filled.MapPin, contentDescription = "Lieu", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Filled.Close, contentDescription = "Fermer", tint = FlowTheme.colors.onBackground)
                }
            }
        }
        item {
            ComponentSection(title = "Outlined") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(imageVector = Icons.Outlined.ArrowLeft, contentDescription = "Retour", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Outlined.Sun, contentDescription = "Soleil", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Outlined.Moon, contentDescription = "Lune", tint = FlowTheme.colors.onBackground)
                    Icon(imageVector = Icons.Outlined.MagnifyingGlass, contentDescription = "Recherche", tint = FlowTheme.colors.onBackground)
                }
            }
        }
        item {
            ComponentSection(title = "Tailles") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(imageVector = Icons.Filled.Sun, contentDescription = null, modifier = Modifier.size(16.dp), tint = FlowTheme.colors.primary)
                    Icon(imageVector = Icons.Filled.Sun, contentDescription = null, modifier = Modifier.size(24.dp), tint = FlowTheme.colors.primary)
                    Icon(imageVector = Icons.Filled.Sun, contentDescription = null, modifier = Modifier.size(32.dp), tint = FlowTheme.colors.primary)
                    Icon(imageVector = Icons.Filled.Sun, contentDescription = null, modifier = Modifier.size(48.dp), tint = FlowTheme.colors.primary)
                }
            }
        }
        item {
            ComponentSection(title = "Couleurs") {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(imageVector = Icons.Filled.Moon, contentDescription = null, tint = FlowTheme.colors.primary)
                    Icon(imageVector = Icons.Filled.Moon, contentDescription = null, tint = FlowTheme.colors.secondary)
                    Icon(imageVector = Icons.Filled.Moon, contentDescription = null, tint = FlowTheme.colors.tertiary)
                    Icon(imageVector = Icons.Filled.Moon, contentDescription = null, tint = FlowTheme.colors.error)
                }
            }
        }
    }
}
