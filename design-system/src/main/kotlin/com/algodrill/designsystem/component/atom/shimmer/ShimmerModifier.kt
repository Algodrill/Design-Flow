package com.algodrill.designsystem.component.atom.shimmer

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.theme.FlowTheme

/**
 * Applies a synchronized linear-gradient shimmer sweep.
 *
 * The animation is created lazily — it only runs when a composable
 * using this modifier is in the composition. All [shimmer] modifiers
 * within the same composition share the same [rememberInfiniteTransition],
 * so they animate in perfect sync (like YouTube / Instagram).
 */
@Composable
fun Modifier.shimmer(widthPx: Float = 1000f): Modifier {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = Motion.SHIMMER, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shimmer_progress",
    )
    val offset = progress * widthPx * 2

    val baseColor = FlowTheme.colors.onSurface.copy(alpha = 0.06f)
    val highlightColor = FlowTheme.colors.onSurface.copy(alpha = 0.15f)

    return background(
        brush = Brush.linearGradient(
            colors = listOf(baseColor, highlightColor, baseColor),
            start = Offset(x = offset - widthPx, y = 0f),
            end = Offset(x = offset, y = 0f),
        ),
    )
}
