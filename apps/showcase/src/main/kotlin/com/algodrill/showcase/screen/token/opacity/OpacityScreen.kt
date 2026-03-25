package com.algodrill.showcase.screen.token.opacity

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

private data class OpacitySample(val name: String, val value: Float)

@Composable
fun OpacityScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        OpacitySample("transparent", FlowTheme.opacity.transparent),
        OpacitySample("lowest", FlowTheme.opacity.lowest),
        OpacitySample("subtle", FlowTheme.opacity.subtle),
        OpacitySample("low", FlowTheme.opacity.low),
        OpacitySample("medium", FlowTheme.opacity.medium),
        OpacitySample("high", FlowTheme.opacity.high),
        OpacitySample("elevated", FlowTheme.opacity.elevated),
        OpacitySample("highest", FlowTheme.opacity.highest),
        OpacitySample("solid", FlowTheme.opacity.solid),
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
                    text = "%.0f%%".format(sample.value * 100),
                    style = FlowTheme.typography.Main.xxSmall.medium,
                    color = FlowTheme.colors.onBackground,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .background(FlowTheme.colors.primary.copy(alpha = sample.value)),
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
private fun OpacityScreenPreview() {
    FlowTheme {
        OpacityScreen()
    }
}