package com.algodrill.designsystem.theme

import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.window.core.layout.WindowSizeClass

enum class WindowSizeScope {
    Compact,
    Medium,
    Expanded,
    Large,
    ExtraLarge,
}

@Composable
fun <T> adaptiveValue(
    compact: T,
    medium: T? = null,
    expanded: T? = null,
    large: T? = null,
    extraLarge: T? = null,
): T {
    val currentScope = LocalWindowSize.current

    // Fallthrough: each breakpoint inherits from the one below if not specified
    val m = medium ?: compact
    val e = expanded ?: m
    val l = large ?: e
    val xl = extraLarge ?: l

    return when (currentScope) {
        WindowSizeScope.Compact -> compact
        WindowSizeScope.Medium -> m
        WindowSizeScope.Expanded -> e
        WindowSizeScope.Large -> l
        WindowSizeScope.ExtraLarge -> xl
    }
}

private const val BREAKPOINT_MEDIUM = 600
private const val BREAKPOINT_EXPANDED = 840
private const val BREAKPOINT_LARGE = 1200
private const val BREAKPOINT_EXTRA_LARGE = 1600

@Composable
fun rememberWindowSizeScope(): WindowSizeScope {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass

    return when {
        windowSizeClass.isWidthAtLeastBreakpoint(BREAKPOINT_EXTRA_LARGE) -> WindowSizeScope.ExtraLarge
        windowSizeClass.isWidthAtLeastBreakpoint(BREAKPOINT_LARGE) -> WindowSizeScope.Large
        windowSizeClass.isWidthAtLeastBreakpoint(BREAKPOINT_EXPANDED) -> WindowSizeScope.Expanded
        windowSizeClass.isWidthAtLeastBreakpoint(BREAKPOINT_MEDIUM) -> WindowSizeScope.Medium
        else -> WindowSizeScope.Compact
    }
}
