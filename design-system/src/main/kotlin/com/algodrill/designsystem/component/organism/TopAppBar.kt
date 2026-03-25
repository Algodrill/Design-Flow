package com.algodrill.designsystem.component.organism

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import com.algodrill.designsystem.theme.PreviewLightDark
import com.algodrill.designsystem.component.atom.Icon
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.theme.FlowTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    isNavigateUpEnabled: Boolean = true,
    iconNavigation: ImageVector = Icons.Outlined.ArrowLeft,
    containerColor: Color = Color.Transparent,
    titleContentColor: Color = FlowTheme.colors.secondary,
    titleStyle: TextStyle = FlowTheme.typography.Main.medium.extraBold,
    navigationIconContentColor: Color = FlowTheme.colors.secondary,
    actionIconContentColor: Color = FlowTheme.colors.secondary,
    navigationIconContentDescription: String? = null,
    actions: @Composable RowScope.() -> Unit = {},
    onNavigationUpAction: () -> Unit = {},
) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = title,
                style = titleStyle,
            )
        },
        navigationIcon = {
            if (isNavigateUpEnabled.not()) {
                return@CenterAlignedTopAppBar
            }
            IconButton(
                onClick = onNavigationUpAction,
            ) {
                Icon(
                    imageVector = iconNavigation,
                    contentDescription = navigationIconContentDescription,
                )
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = containerColor,
            titleContentColor = titleContentColor,
            navigationIconContentColor = navigationIconContentColor,
            actionIconContentColor = actionIconContentColor,
        ),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@PreviewLightDark
@Composable
private fun TopAppBarPreview() {
    TopAppBar(title = "Top App Bar")
}
