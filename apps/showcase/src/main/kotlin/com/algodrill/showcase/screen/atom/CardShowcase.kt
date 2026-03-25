package com.algodrill.showcase.screen.atom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.card.Card
import com.algodrill.designsystem.component.atom.card.style.CardStyleVariants
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun CardShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Default (filled)") {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Box(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Card avec couleurs par defaut",
                            style = FlowTheme.typography.Main.small.regular,
                        )
                    }
                }
            }
        }
        item {
            ComponentSection(title = "Secondary") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    style = CardStyleVariants.secondary(),
                ) {
                    Box(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Card secondary",
                            style = FlowTheme.typography.Main.small.regular,
                        )
                    }
                }
            }
        }
        item {
            ComponentSection(title = "Tertiary") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    style = CardStyleVariants.tertiary(),
                ) {
                    Box(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Card tertiary",
                            style = FlowTheme.typography.Main.small.regular,
                        )
                    }
                }
            }
        }
    }
}
