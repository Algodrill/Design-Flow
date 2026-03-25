package com.algodrill.designsystem.component.organism

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.algodrill.designsystem.theme.FlowTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrimaryTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    containerColor: Color = FlowTheme.colors.background,
    contentColor: Color = FlowTheme.colors.primary,
    tabs: @Composable () -> Unit,
) {
    androidx.compose.material3.PrimaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        tabs = tabs,
    )
}
