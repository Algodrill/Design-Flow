# Adaptive Layout

ShowsFlow integrates an adaptive value system that automatically adjusts components based on the actual window size of the application. This system is built on top of `material3-adaptive` and integrates directly into `FlowTheme`.

## Why?

On Android, the same application can run on:
- A phone in portrait (< 600dp)
- A phone in landscape or a small foldable (600-840dp)
- A tablet (840-1200dp)
- A large screen, Chromebook, or Samsung DeX (> 1200dp)

A component designed for a phone will be too small on a tablet. A component designed for a tablet will be too large on a phone. The adaptive system solves this problem by adjusting values (sizes, spacing, typography) based on the window width.

## Architecture

```mermaid
graph TD
    MAT["material3-adaptive<br/>currentWindowAdaptiveInfo()"] -->|"window width dp"| WSS["WindowSizeScope<br/>(enum)"]
    WSS -->|"CompositionLocal"| FT["FlowTheme<br/>LocalWindowSize"]
    FT -->|"reads from"| AV["adaptiveValue()<br/>(composable function)"]
    AV -->|"returns T"| COMP["Components"]
    AV -->|"returns T"| SV["StyleVariants"]
```

### Window Measurement

The system uses `currentWindowAdaptiveInfo()` from `material3-adaptive` which measures the **actual window width** — not the screen width. This guarantees correct behavior in:
- **Split-screen**: the window is half the screen
- **Freeform windowing** (Samsung DeX, Chromebooks): the window is resizable
- **Foldables**: the size changes when the device unfolds

The legacy approach (`LocalConfiguration.screenWidthDp`) measured the entire screen width, which gave incorrect values in multi-window mode.

### Breakpoints

| WindowSizeScope | Window Width | Typical Devices |
|-----------------|-------------|-----------------|
| `Compact` | < 600dp | 99.96% of phones in portrait |
| `Medium` | 600dp — 839dp | Tablets in portrait, unfolded foldables |
| `Expanded` | 840dp — 1199dp | Tablets in landscape |
| `Large` | 1200dp — 1599dp | Large tablet screens |
| `ExtraLarge` | >= 1600dp | Desktop screens, Chromebooks |

These breakpoints are aligned with [Material 3 Window Size Classes](https://developer.android.com/develop/ui/compose/layouts/adaptive/use-window-size-classes).

## API

### `adaptiveValue()`

Composable function that returns a different value based on the window size:

```kotlin
@Composable
fun <T> adaptiveValue(
    compact: T,
    medium: T? = null,
    expanded: T? = null,
    large: T? = null,
    extraLarge: T? = null,
): T
```

**Automatic fallthrough**: each breakpoint inherits from the one below if not specified.

```
compact → medium → expanded → large → extraLarge
   ↓         ↓         ↓         ↓
provided  provided? provided? provided?
   ↓       else ↓   else ↓   else ↓
 value    compact   medium   expanded
```

### Examples

```kotlin
// Only compact and expanded change → medium inherits from compact
val imageSize = adaptiveValue(
    compact = 56.dp,
    expanded = 72.dp,
)
// Compact: 56.dp, Medium: 56.dp, Expanded+: 72.dp

// Three breakpoints defined
val headerHeight = adaptiveValue(
    compact = 200.dp,
    medium = 250.dp,
    expanded = 300.dp,
)

// Works with any type
val columns = adaptiveValue(
    compact = 1,
    medium = 2,
    expanded = 3,
)

val titleStyle = adaptiveValue(
    compact = FlowTheme.typography.Main.large.extraBold,
    expanded = FlowTheme.typography.Main.xLarge.extraBold,
)
```

### `WindowSizeScope` (enum)

```kotlin
enum class WindowSizeScope {
    Compact,
    Medium,
    Expanded,
    Large,
    ExtraLarge,
}
```

Directly accessible via the CompositionLocal if needed:

```kotlin
val windowSize = LocalWindowSize.current
if (windowSize >= WindowSizeScope.Expanded) {
    // Tablet layout
}
```

## Usage in Components

### Direct Usage

Components can call `adaptiveValue()` directly for properties that are specific to their internal layout:

```kotlin
@Composable
fun ConcertCard(/* ... */) {
    val imageSize = adaptiveValue(compact = 56.dp, medium = 64.dp, expanded = 72.dp)
    // ...
}
```

| Component | Property | Compact | Medium | Expanded |
|-----------|----------|---------|--------|----------|
| `ConcertCard` | Artist image | 56dp | 64dp | 72dp |
| `SearchBar` | Icon sizes | 20dp | 22dp | 24dp |
| `ConcertList` | Item spacing | `space.s` (8dp) | `space.m` (16dp) | `space.m` |

### Usage in StyleVariants

The Style + Variants pattern (see [Component Styles](component-styles.md)) uses `adaptiveValue()` inside `StyleVariants` factory functions. This makes responsive styling automatic — components scale up on larger screens without any extra code at the call site.

```kotlin
object ButtonStyleVariants {

    @Composable
    fun primary(): ButtonStyle =
        ButtonStyle(
            textStyle = adaptiveValue(
                compact = FlowTheme.typography.Main.small.semiBold,
                expanded = FlowTheme.typography.Main.medium.semiBold,
            ),
            // ...
        )
}
```

| StyleVariants | Property | Compact | Expanded |
|---------------|----------|---------|----------|
| `ButtonStyleVariants` | `textStyle` | `small.semiBold` | `medium.semiBold` |
| `TextButtonStyleVariants` | `textStyle` | `small.semiBold` / `small.regular` | `medium.semiBold` / `medium.regular` |
| `ChipStyleVariants` | `textStyle` | `small.semiBold` | `medium.semiBold` |
| `CardStyleVariants` | `shape` (radius) | `radius.m` | `radius.l` |

### Adapted App Components

| Component | Property | Compact | Medium | Expanded |
|-----------|----------|---------|--------|----------|
| `ConcertDetailContent` | Header image height | 200dp | 250dp | 300dp |

## Integration in FlowTheme

`WindowSizeScope` is computed in `FlowTheme` and distributed via `CompositionLocalProvider`:

```kotlin
@Composable
fun FlowTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    windowSize: WindowSizeScope = rememberWindowSizeScope(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalWindowSize provides windowSize,
        // ... other tokens
    ) {
        content()
    }
}
```

The `windowSize` parameter is injectable for tests and previews:

```kotlin
// Force a breakpoint in preview
FlowTheme(windowSize = WindowSizeScope.Expanded) {
    ConcertCard(/* ... */)
}
```

## When to Use adaptiveValue?

**Use for:**
- Image and icon sizes
- Header/hero heights
- Number of columns in a grid
- Typography sizes in StyleVariants
- Shape/radius in StyleVariants
- Max height of dropdowns/modals
- Spacing between list items

**Do not use for:**
- Theme tokens (space, radius, etc.) — they are already consistent
- Components that adapt naturally (fillMaxWidth, weight)
- Colors — they do not change across screen sizes
- Values that do not change visually between breakpoints

## Adding adaptiveValue to a Component

1. Import `import com.algodrill.designsystem.theme.adaptiveValue`
2. Replace the fixed value with an `adaptiveValue()` call:

```kotlin
// Before
Image(modifier = Modifier.size(56.dp))

// After
val imageSize = adaptiveValue(compact = 56.dp, medium = 64.dp, expanded = 72.dp)
Image(modifier = Modifier.size(imageSize))
```

3. Only define the breakpoints that actually change (fallthrough handles the rest)
4. Test visually on at least Compact and Expanded
