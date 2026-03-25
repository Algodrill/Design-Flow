package com.algodrill.showcase.screen.token.typography

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.R

@Composable
fun SampleTypographyItem(
    title: String,
    style: TextStyle,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(
            text = title,
            maxLines = 1,
            color = FlowTheme.colors.onBackground,
            overflow = TextOverflow.Ellipsis,
        )

        Text(
            text = stringResource(R.string.tokens_typography_text),
            color = FlowTheme.colors.onBackground,
            style = style,
        )
    }
}

@Preview
@Composable
private fun TypographyItemPreview() {
    FlowTheme {
        Surface {
            SampleTypographyItem(
                title = "Sample",
                style = FlowTheme.typography.Main.medium.extraBold,
            )
        }
    }
}