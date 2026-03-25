package com.algodrill.designsystem.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.algodrill.designsystem.component.token.color.Colors
import com.algodrill.designsystem.component.token.color.darkColors
import com.algodrill.designsystem.component.token.color.lightColors
import com.algodrill.designsystem.component.token.elevation.Elevation
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.component.token.opacity.Opacity
import com.algodrill.designsystem.component.token.radius.Radius
import com.algodrill.designsystem.component.token.space.Space
import com.algodrill.designsystem.component.token.typography.Typography

val LocalColors = staticCompositionLocalOf { lightColors }
val LocalElevation = staticCompositionLocalOf { Elevation() }
val LocalMotion = staticCompositionLocalOf { Motion() }
val LocalOpacity = staticCompositionLocalOf { Opacity() }
val LocalRadius = staticCompositionLocalOf { Radius() }
val LocalSpace = staticCompositionLocalOf { Space() }
val LocalTypography = staticCompositionLocalOf { Typography }
val LocalWindowSize = staticCompositionLocalOf { WindowSizeScope.Compact }

@Composable
fun FlowTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    windowSize: WindowSizeScope = rememberWindowSizeScope(),
    content: @Composable () -> Unit,
) {
    val colors = if (isDarkTheme) darkColors else lightColors
    val elevation = Elevation()
    val motion = Motion()
    val opacity = Opacity()
    val radius = Radius()
    val space = Space()
    val typography = Typography

    // optional: Force status bar icon color based on theme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !isDarkTheme
        }
    }

    CompositionLocalProvider(
        LocalColors provides colors,
        LocalElevation provides elevation,
        LocalMotion provides motion,
        LocalOpacity provides opacity,
        LocalRadius provides radius,
        LocalSpace provides space,
        LocalTypography provides typography,
        LocalWindowSize provides windowSize,
    ) {
        content()
    }
}

@Composable
fun isSystemInDarkTheme(): Boolean = isSystemInDarkTheme()

object FlowTheme {
    val colors: Colors
        @Composable
        get() = LocalColors.current

    val elevation: Elevation
        @Composable
        get() = LocalElevation.current

    val motion: Motion
        @Composable
        get() = LocalMotion.current

    val opacity: Opacity
        @Composable
        get() = LocalOpacity.current

    val radius: Radius
        @Composable
        get() = LocalRadius.current

    val space: Space
        @Composable
        get() = LocalSpace.current

    val typography: Typography
        @Composable
        get() = LocalTypography.current
}
