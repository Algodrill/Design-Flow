package com.algodrill.designsystem.component.atom

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import com.algodrill.designsystem.theme.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.outlined.ArrowLeft
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun CircleIconButton(
    imageVector: ImageVector,
    onClick: () -> Unit,
    accessibilityLabel: String,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    color: Color = FlowTheme.colors.surface.copy(alpha = FlowTheme.opacity.elevated),
) {
    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(size)
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .semantics {
                contentDescription = accessibilityLabel
                role = Role.Button
            },
        shape = CircleShape,
        color = color,
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize(),
        ) {
            Icon(imageVector = imageVector, contentDescription = null)
        }
    }
}

@PreviewLightDark
@Composable
private fun CircleIconButtonPreview() {
    FlowTheme {
        CircleIconButton(
            imageVector = Icons.Outlined.ArrowLeft,
            onClick = {},
            accessibilityLabel = "Go back",
        )
    }
}
