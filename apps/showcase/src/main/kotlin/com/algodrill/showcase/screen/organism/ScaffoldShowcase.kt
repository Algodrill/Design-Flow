package com.algodrill.showcase.screen.organism

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.organism.Scaffold
import com.algodrill.designsystem.component.organism.TopAppBar
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun ScaffoldShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        item {
            ComponentSection(title = "Avec TopBar") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = "Mon App",
                                isNavigateUpEnabled = false,
                                containerColor = FlowTheme.colors.primaryContainer,
                                titleContentColor = FlowTheme.colors.onPrimaryContainer,
                            )
                        },
                    ) { padding ->
                        Box(
                            modifier = Modifier.padding(padding),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "Contenu du Scaffold",
                                style = FlowTheme.typography.Main.small.regular,
                                color = FlowTheme.colors.onBackground,
                            )
                        }
                    }
                }
            }
        }
        item {
            ComponentSection(title = "Avec TopBar + BottomBar") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = "Mon App",
                                isNavigateUpEnabled = true,
                                containerColor = FlowTheme.colors.primaryContainer,
                                titleContentColor = FlowTheme.colors.onPrimaryContainer,
                                navigationIconContentColor = FlowTheme.colors.onPrimaryContainer,
                                onNavigationUpAction = {},
                            )
                        },
                        bottomBar = {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                                color = FlowTheme.colors.secondaryContainer,
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "Bottom Bar",
                                        style = FlowTheme.typography.Main.xSmall.medium,
                                        color = FlowTheme.colors.onSecondaryContainer,
                                    )
                                }
                            }
                        },
                    ) { padding ->
                        Box(
                            modifier = Modifier.padding(padding),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "Contenu entre les barres",
                                style = FlowTheme.typography.Main.small.regular,
                                color = FlowTheme.colors.onBackground,
                            )
                        }
                    }
                }
            }
        }
    }
}
