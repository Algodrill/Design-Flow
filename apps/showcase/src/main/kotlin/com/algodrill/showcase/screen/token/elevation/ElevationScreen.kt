package com.algodrill.showcase.screen.token.elevation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

private data class ElevationSample(val name: String, val value: Dp)

@Composable
fun ElevationScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        ElevationSample("none", FlowTheme.elevation.none),
        ElevationSample("raised", FlowTheme.elevation.raised),
        ElevationSample("low", FlowTheme.elevation.low),
        ElevationSample("medium", FlowTheme.elevation.medium),
        ElevationSample("high", FlowTheme.elevation.high),
        ElevationSample("overlay", FlowTheme.elevation.overlay),
    )

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(16.dp),
    ) {
        items(items) { sample ->
            Column(modifier = Modifier.fillMaxWidth()) {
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
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    color = FlowTheme.colors.surface,
                    content = {},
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
private fun ElevationScreenPreview() {
    FlowTheme {
        ElevationScreen()
    }
}
