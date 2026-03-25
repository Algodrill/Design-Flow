package com.algodrill.designsystem.component.atom

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Tab(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    text: @Composable (() -> Unit)? = null,
) {
    androidx.compose.material3.Tab(
        selected = selected,
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        text = text,
    )
}
