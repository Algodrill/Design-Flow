package com.algodrill.showcase.screen.token.typography

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Tab
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.organism.PrimaryTabRow
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun TypographyScreen(modifier: Modifier = Modifier) {
    Column {
        var selectedTab by remember { mutableIntStateOf(0) }
        val tabTitles = listOf("Main", "Alternate")
        PrimaryTabRow(
            selectedTabIndex = selectedTab,
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(text = title) },
                )
            }
        }

        val items = when (selectedTab) {
            0 -> SampleTypography.mainFontCollection()
            1 -> SampleTypography.alternateFontCollection()
            else -> emptyList()
        }
        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp),
        ) {
            items(
                items = items,
                key = { (title, _) -> title },
            ) { (title, style) ->
                SampleTypographyItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    title = title,
                    style = style,
                )
            }

            item {
                Spacer(modifier = Modifier.navigationBarsPadding())
            }
        }
    }
}

@Preview
@Composable
private fun TypographyScreenPreview() {
    FlowTheme {
        Surface {
            TypographyScreen()
        }
    }
}
