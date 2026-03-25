package com.algodrill.showcase.screen.token.space

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

private data class SpaceSample(val name: String, val value: Dp)

@Composable
fun SpaceScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        SpaceSample("none", FlowTheme.space.none),
        SpaceSample("quark", FlowTheme.space.quark),
        SpaceSample("xs", FlowTheme.space.xs),
        SpaceSample("s", FlowTheme.space.s),
        SpaceSample("m", FlowTheme.space.m),
        SpaceSample("l", FlowTheme.space.l),
        SpaceSample("xl", FlowTheme.space.xl),
        SpaceSample("xxl", FlowTheme.space.xxl),
    )

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(16.dp),
    ) {
        items(items) { sample ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.width(100.dp)) {
                    Text(
                        text = sample.name,
                        style = FlowTheme.typography.Main.xSmall.semiBold,
                        color = FlowTheme.colors.onBackground,
                    )
                    Text(
                        text = "${sample.value}",
                        style = FlowTheme.typography.Main.xxSmall.medium,
                        color = FlowTheme.colors.onBackground,
                    )
                }
                Box(
                    modifier = Modifier
                        .height(24.dp)
                        .width(sample.value.coerceAtLeast(2.dp))
                        .background(FlowTheme.colors.primary),
                )
            }
        }

        item {
            Spacer(modifier = Modifier.navigationBarsPadding())
        }
    }
}

@Preview
@Composable
private fun SpaceScreenPreview() {
    FlowTheme {
        SpaceScreen()
    }
}