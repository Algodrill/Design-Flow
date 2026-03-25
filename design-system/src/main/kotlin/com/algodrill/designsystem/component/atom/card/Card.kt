package com.algodrill.designsystem.component.atom.card

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.atom.card.style.CardStyle
import com.algodrill.designsystem.component.atom.card.style.CardStyleVariants
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun Card(
    modifier: Modifier = Modifier,
    style: CardStyle = CardStyleVariants.filled(),
    content: @Composable () -> Unit,
) {
    androidx.compose.material3.Card(
        modifier = modifier,
        shape = style.shape,
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = style.containerColor,
            contentColor = style.contentColor,
        ),
        content = { content() },
    )
}

@PreviewLightDark
@Composable
private fun CardFilledPreview() {
    FlowTheme {
        Card { Text(text = "Filled Card") }
    }
}

@PreviewLightDark
@Composable
private fun CardSecondaryPreview() {
    FlowTheme {
        Card(style = CardStyleVariants.secondary()) { Text(text = "Secondary Card") }
    }
}

@PreviewLightDark
@Composable
private fun CardTertiaryPreview() {
    FlowTheme {
        Card(style = CardStyleVariants.tertiary()) { Text(text = "Tertiary Card") }
    }
}
