package com.algodrill.showcase.screen.token.radius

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

private data class RadiusSample(val name: String, val value: Dp)

@Composable
fun RadiusScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        RadiusSample("none", FlowTheme.radius.none),
        RadiusSample("xs", FlowTheme.radius.xs),
        RadiusSample("s", FlowTheme.radius.s),
        RadiusSample("m", FlowTheme.radius.m),
        RadiusSample("l", FlowTheme.radius.l),
        RadiusSample("xl", FlowTheme.radius.xl),
        RadiusSample("max", FlowTheme.radius.max),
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
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(sample.value))
                        .background(FlowTheme.colors.primaryContainer),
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
private fun RadiusScreenPreview() {
    FlowTheme {
        RadiusScreen()
    }
}