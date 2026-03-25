# Component Styles

## Overview

The design system uses a **Style + Variants** pattern to separate visual styling from component logic. Each styled component has:

- A **`Style`** data class — holds all visual properties (colors, typography, shape)
- A **`StyleVariants`** object — provides `@Composable` factory functions for predefined style presets
- The **component** itself — accepts a `style` parameter with a sensible default

This approach keeps components simple and focused on layout/behavior, while making it easy to create and switch between visual variants.

## Architecture

```mermaid
graph TD
    SV["StyleVariants<br/>(factory functions)"] -->|"creates"| S["Style<br/>(data class)"]
    S -->|"passed to"| C["Component<br/>(composable)"]
    FT["FlowTheme<br/>(tokens)"] -->|"provides values"| SV
    AV["adaptiveValue()<br/>(responsive)"] -->|"varies by screen size"| SV
```

## File Structure

Each styled component lives in its own subdirectory:

```
atom/
└── button/
    ├── Button.kt                    # Component
    └── style/
        ├── ButtonStyle.kt           # Data class
        └── ButtonStyleVariants.kt   # Factory functions
```

## Pattern

### 1. Style Data Class

A plain `data class` holding only visual properties. No logic, no theme references.

```kotlin
data class ButtonStyle(
    val textStyle: TextStyle,
    val color: Color,
    val contentColor: Color,
    val shape: Shape,
)
```

### 2. StyleVariants Object

An `object` with `@Composable` factory functions that read from `FlowTheme` and `adaptiveValue()`. Each function represents a named variant.

```kotlin
object ButtonStyleVariants {

    @Composable
    fun primary(): ButtonStyle =
        ButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            color = FlowTheme.colors.primary,
            contentColor = FlowTheme.colors.onPrimary,
            shape = RoundedCornerShape(FlowTheme.radius.m),
        )

    @Composable
    fun secondary(): ButtonStyle =
        ButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            color = FlowTheme.colors.secondary,
            contentColor = FlowTheme.colors.onSecondary,
            shape = RoundedCornerShape(FlowTheme.radius.m),
        )
}
```

### 3. Component

The composable accepts a `style` parameter with a default variant. It reads values from the style instead of the theme directly.

```kotlin
@Composable
fun Button(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: ButtonStyle = ButtonStyleVariants.primary(),
) {
    Surface(
        shape = style.shape,
        color = style.color,
        contentColor = style.contentColor,
    ) {
        Text(text = text, style = style.textStyle)
    }
}
```

## Styled Components

### Button

| Variant | Typography | Color | Shape |
|---------|-----------|-------|-------|
| `primary()` | `small.semiBold` / `medium.semiBold` | `primary` / `onPrimary` | `radius.m` |
| `secondary()` | `small.semiBold` / `medium.semiBold` | `secondary` / `onSecondary` | `radius.m` |

### Card

| Variant | Shape | Container Color |
|---------|-------|----------------|
| `filled()` | `radius.m` / `radius.l` | `primaryContainer` |
| `secondary()` | `radius.m` / `radius.l` | `secondaryContainer` |
| `tertiary()` | `radius.m` / `radius.l` | `tertiaryContainer` |

### TextButton

| Variant | Typography | Color |
|---------|-----------|-------|
| `primary()` | `small.semiBold` / `medium.semiBold` | `primary` |
| `subtle()` | `small.regular` / `medium.regular` | `onSurface` (60%) |
| `destructive()` | `small.semiBold` / `medium.semiBold` | `error` |

### FilterChip

| Variant | Typography | Selected Color | Unselected Color |
|---------|-----------|---------------|-----------------|
| `filled()` | `small.semiBold` / `medium.semiBold` | `primary` | `onSurface` (subtle) |

> Values shown as `compact` / `expanded` when they use `adaptiveValue()`.

## Usage

### Basic — use the default variant

```kotlin
Button(text = "Confirm", onClick = { /* ... */ })
```

### Switch variant

```kotlin
Button(
    text = "Cancel",
    onClick = { /* ... */ },
    style = ButtonStyleVariants.secondary(),
)
```

### Custom one-off style

```kotlin
Button(
    text = "Special",
    onClick = { /* ... */ },
    style = ButtonStyle(
        textStyle = FlowTheme.typography.Main.medium.bold,
        color = FlowTheme.colors.error,
        contentColor = FlowTheme.colors.onError,
        shape = RoundedCornerShape(FlowTheme.radius.xl),
    ),
)
```

## When to Apply This Pattern

**Good candidates:**
- Components with multiple visual variants (primary/secondary, filled/outlined)
- Components where colors, typography, or shapes vary between use cases
- Components reused across multiple screens with different styling

**Not needed for:**
- Components with a single visual appearance (Divider, ShimmerBox)
- Components where the visual variation is a single property (e.g. just a color parameter)
- Wrapper components that delegate styling to their children

## Adding a New Style Variant

1. Add a new `@Composable fun` in the `StyleVariants` object
2. Use `FlowTheme` tokens for all values
3. Use `adaptiveValue()` for properties that should scale with screen size (typically typography and shape)
4. Add a `@PreviewLightDark` preview in the component file to visualize the new variant
