package com.algodrill.showcase.screen.token.color

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun ColorsScreen(modifier: Modifier = Modifier) {
    val colorList = SampleColors.colorList
    Column {
        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp),
        ) {
            items(colorList) { (titleRes, color) ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(id = titleRes),
                        color = FlowTheme.colors.onBackground,
                        style = FlowTheme.typography.Main.xSmall.semiBold,
                    )

                    Text(
                        text = color.formatHexString(),
                        color = FlowTheme.colors.onBackground,
                        style = FlowTheme.typography.Main.xxSmall.medium,
                    )

                    Text(
                        text = color.formatRgbString(),
                        color = FlowTheme.colors.onBackground,
                        style = FlowTheme.typography.Main.xxSmall.medium,
                    )


                    SampleColorItem(
                        modifier = Modifier
                            .fillMaxSize()
                            .border(
                                width = 1.dp,
                                color = FlowTheme.colors.primary,
                            ),
                        color = color,
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.navigationBarsPadding())
            }
        }
    }
}

@Preview
@Composable
private fun ColorsScreenPreview() {
    FlowTheme {
        ColorsScreen()
    }
}
