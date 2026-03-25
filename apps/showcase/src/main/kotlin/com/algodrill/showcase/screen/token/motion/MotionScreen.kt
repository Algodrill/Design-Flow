package com.algodrill.showcase.screen.token.motion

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.card.Card
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.theme.FlowTheme

private data class MotionSample(val name: String, val durationMs: Int)

@Composable
fun MotionScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        MotionSample("durationShort", FlowTheme.motion.durationShort),
        MotionSample("durationMedium", FlowTheme.motion.durationMedium),
        MotionSample("durationLong", FlowTheme.motion.durationLong),
        MotionSample("SHIMMER (const)", Motion.SHIMMER),
    )

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(16.dp),
    ) {
        items(items) { sample ->
            Card(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = sample.name,
                        style = FlowTheme.typography.Main.xSmall.semiBold,
                        color = FlowTheme.colors.onPrimaryContainer,
                    )
                    Text(
                        text = "${sample.durationMs}ms",
                        style = FlowTheme.typography.Main.xxSmall.medium,
                        color = FlowTheme.colors.onPrimaryContainer,
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.navigationBarsPadding())
        }
    }
}

@Preview
@Composable
private fun MotionScreenPreview() {
    FlowTheme {
        MotionScreen()
    }
}
