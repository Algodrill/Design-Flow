package com.algodrill.showcase.screen.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.card.Card
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun ShowcaseItemList(
    items: List<String>,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
    ) {
        items(items) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onItemClick(item) },
            ) {
                Box(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = item,
                        style = FlowTheme.typography.Main.medium.regular,
                        color = FlowTheme.colors.onPrimaryContainer,
                    )
                }
            }
        }
    }
}
