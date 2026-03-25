# Design System

## Token Hierarchy

```mermaid
graph TD
    FT["FlowTheme"] --> Colors
    FT --> Typography
    FT --> Space
    FT --> Radius
    FT --> Opacity
    FT --> Motion
    FT --> Elevation
    Colors --> LC["LightColors"]
    Colors --> DC["DarkColors"]
    Typography --> Inter["Inter (Main)"]
    Typography --> Montserrat["Montserrat (Alternate)"]
```

## Architecture

The design system is an Android Library module (`com.algodrill.designsystem`) with no project dependency. It exposes `material3` via `api()` so consumers do not need to declare it.

```
design-system/src/main/kotlin/com/algodrill/designsystem/
├── component/
│   ├── atom/          # 12 composants de base
│   ├── molecule/      # 4 composants composites
│   ├── organism/      # 4 compositions complexes
│   └── token/         # Design tokens
│       ├── color/     # Colors, DarkColors, LightColors, PaletteTokens
│       ├── elevation/ # Elevation
│       ├── icon/      # Icons (filled + outlined vectors)
│       │   └── filled/  # Close, LocationPin, Search, Settings
│       ├── motion/    # Motion (animation durations)
│       ├── opacity/   # Opacity
│       ├── radius/    # Radius
│       ├── space/     # Space
│       └── typography/ # Typography, FontWeightVariant, font families
└── theme/
    ├── FlowTheme.kt          # Theme composable + FlowTheme object
    ├── WindowSize.kt         # WindowSizeScope + adaptiveValue()
    └── PreviewAnnotations.kt # @PreviewLightDark, @PreviewDevices
```

## Theme

`FlowTheme` is the entry point. It provides all design tokens via `CompositionLocal` and supports dark/light mode.

```kotlin
FlowTheme(isDarkTheme = false) {
    // Access tokens:
    FlowTheme.colors.primary
    FlowTheme.typography.Main.medium.bold
    FlowTheme.space.m
    FlowTheme.radius.l
    FlowTheme.elevation.high
    FlowTheme.opacity.medium
    FlowTheme.motion.durationMedium
}
```

## Design Tokens

### Colors

20 semantic color slots. Light uses pure white (`#FFFFFF`) backgrounds with deep black (`#0E0E0E`) text; dark uses deep black backgrounds with pure white text.

| Slot | Description |
|------|-------------|
| `primary` / `onPrimary` | Primary brand color and content on it |
| `primaryContainer` / `onPrimaryContainer` | Primary container and content |
| `secondary` / `onSecondary` | Secondary color and content |
| `secondaryContainer` / `onSecondaryContainer` | Secondary container and content |
| `tertiary` / `onTertiary` | Tertiary color and content |
| `tertiaryContainer` / `onTertiaryContainer` | Tertiary container and content |
| `background` / `onBackground` | Background and content |
| `surface` / `onSurface` | Surface and content |
| `error` / `onError` | Error color and content |
| `errorContainer` / `onErrorContainer` | Error container and content |

Light and dark palettes are defined in `LightColors.kt` / `DarkColors.kt`, based on palette tokens from `PaletteTokens.kt`.

### Space

| Token | Value |
|-------|-------|
| `none` | 0 dp |
| `quark` | 2 dp |
| `xs` | 4 dp |
| `s` | 8 dp |
| `m` | 16 dp |
| `l` | 24 dp |
| `xl` | 32 dp |
| `xxl` | 48 dp |

### Radius

| Token | Value |
|-------|-------|
| `none` | 0 dp |
| `xs` | 4 dp |
| `s` | 8 dp |
| `m` | 12 dp |
| `l` | 16 dp |
| `xl` | 24 dp |
| `max` | 64 dp |

### Elevation

| Token | Value |
|-------|-------|
| `none` | 0 dp |
| `raised` | 1 dp |
| `low` | 2 dp |
| `medium` | 4 dp |
| `high` | 8 dp |
| `overlay` | 12 dp |

### Opacity

| Token | Value |
|-------|-------|
| `transparent` | 0.00 |
| `lowest` | 0.04 |
| `low` | 0.12 |
| `medium` | 0.38 |
| `high` | 0.60 |
| `highest` | 0.87 |
| `solid` | 1.00 |

### Motion

| Token | Value | Companion Constant |
|-------|-------|--------------------|
| `durationShort` | 150 ms | `Motion.SHORT` |
| `durationMedium` | 300 ms | `Motion.MEDIUM` |
| `durationLong` | 500 ms | `Motion.LONG` |
| - | 800 ms | `Motion.SHIMMER` |

Use `Motion.MEDIUM`, `Motion.SHORT`, etc. as `const val` in non-Composable contexts (navigation transitions, animation specs).

### Icons

Custom vector icons defined in Kotlin code (no XML resources). Organized by style:

| Icon | Filled | Outlined |
|------|--------|----------|
| `ArrowLeft` | `Icons.Filled.ArrowLeft` | `Icons.Outlined.ArrowLeft` |
| `Close` | `Icons.Filled.Close` | — |
| `LocationPin` | `Icons.Filled.LocationPin` | — |
| `Moon` | `Icons.Filled.Moon` | — |
| `Search` | `Icons.Filled.Search` | — |
| `Settings` | `Icons.Filled.Settings` | — |
| `Sun` | `Icons.Filled.Sun` | — |

Usage:
```kotlin
Icon(
    imageVector = Icons.Filled.Search,
    contentDescription = "Search",
)
```

### Typography

Two font families: **Inter** (main) and **Montserrat** (alternate).

Access via `FlowTheme.typography.Main` or `FlowTheme.typography.Alternate`.

**Size scale:** `xxxxSmall` -> `xxxSmall` -> `xxSmall` -> `xSmall` -> `small` -> `medium` -> `large` -> `xLarge` -> `xxLarge` -> `xxxLarge` -> `xxxxLarge` -> `xxxxxLarge` -> `xxxxxxLarge`

**Weight variants** (for each size): `extraBold`, `bold`, `semiBold`, `medium`, `regular`, `light`

```kotlin
// Example: medium size, bold weight, Inter font
FlowTheme.typography.Main.medium.bold

// Example: large size, light weight, Montserrat font
FlowTheme.typography.Alternate.large.light
```

## Components

### Atoms

| Component | File | Key Parameters |
|-----------|------|----------------|
| `Text` | `atom/Text.kt` | `text`, `style` (default `Main.medium.regular`), `color`, `maxLines`, `overflow` |
| `Icon` | `atom/Icon.kt` | `imageVector` or `painter`, `contentDescription`, `tint` |
| `CircleIconButton` | `atom/CircleIconButton.kt` | `imageVector`, `onClick`, `accessibilityLabel`, `size`, `color` |
| `IconButton` | `atom/IconButton.kt` | `imageVector` or `painter`, `onClick`, `enabled`, `colors` |
| `Button` | `atom/button/Button.kt` | `text`, `onClick`, `enabled`, `style: ButtonStyle` (via `ButtonStyleVariants`) |
| `Checkbox` | `atom/Checkbox.kt` | `checked`, `enabled`, `color`, `disabledColor` |
| `RadioButton` | `atom/RadioButton.kt` | `selected`, `enabled`, `onClick`, color params |
| `CircularProgress` | `atom/CircularProgress.kt` | `strokeWidth`, `color` |
| `Card` | `atom/card/Card.kt` | `style: CardStyle` (via `CardStyleVariants`), `content` |
| `Surface` | `atom/Surface.kt` | `shape`, `color`, `contentColor`, `tonalElevation`, `shadowElevation`, `content` |
| `Tab` | `atom/Tab.kt` | (wraps Material 3 Tab) |
| `Image` | `atom/Image.kt` | (wraps Image composable) |

### Molecules

| Component | File | Key Parameters |
|-----------|------|----------------|
| `FlowConcertCard` | `molecule/FlowConcertCard.kt` | `artistName`, `date`, `venue`, `artistImage` (Painter). Rounded image, bold name, date/venue subtitle. Full accessibility via `strings_cd.xml`. |
| `FlowSearchBar` | `molecule/FlowSearchBar.kt` | `query`, `onQueryChanged`, `onClear`, `placeholder`, `isDropdownVisible`, `dropdownContent`. Docked search bar with suggestion dropdown. |
| `CheckboxTextView` | `molecule/CheckboxTextView.kt` | `text`, `checked`, `onCheckedChange`, `enabled`, `textColor` |
| `RadioButtonTextView` | `molecule/RadioButtonTextView.kt` | `text`, `selected`, `onSelectedChange`, `enabled`, `textColor` |

### Organisms

| Component | File | Key Parameters |
|-----------|------|----------------|
| `FlowConcertList` | `organism/FlowConcertList.kt` | `concerts` (list of `ConcertItem`), `contentPadding`. Vertical scrollable list with `FlowTheme.space` spacing. |
| `TopAppBar` | `organism/TopAppBar.kt` | `title`, `isNavigateUpEnabled`, `iconNavigation`, `actions`, `onNavigationUpAction`, color/style params |
| `Scaffold` | `organism/Scaffold.kt` | `topBar`, `bottomBar`, `floatingActionButton`, `containerColor`, `content` |
| `TabRow` | `organism/TabRow.kt` | (wraps Material 3 TabRow) |

## CompositionLocal and Theme

`FlowTheme` distributes all tokens via `CompositionLocalProvider`. Each token is accessible via a `staticCompositionLocalOf`:

```kotlin
@Composable
fun FlowTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
)

// Access tokens in any child composable:
object FlowTheme {
    val colors: Colors          // Color palette (light/dark)
    val elevation: Elevation
    val motion: Motion
    val opacity: Opacity
    val radius: Radius
    val space: Space
    val typography: Typography  // .Main (Inter) / .Alternate (Montserrat)
}
```

`FlowTheme` also manages the system status bar appearance (light/dark icons depending on the theme).

## Adaptive Layout

Design system components adapt to the window size via `adaptiveValue()`. This function returns a different value based on the current breakpoint (`Compact`, `Medium`, `Expanded`, `Large`, `ExtraLarge`).

```kotlin
val imageSize = adaptiveValue(compact = 56.dp, medium = 64.dp, expanded = 72.dp)
```

Adapted components:
- **FlowConcertCard** — artist image size (56/64/72dp)
- **FlowSearchBar** — icon sizes (20/22/24dp)
- **FlowConcertList** — item spacing (space.s / space.m)

See [Adaptive Layout](adaptive-layout.md) for the full guide.

## Preview Annotations

Custom multi-preview annotations are defined in `theme/PreviewAnnotations.kt`:

| Annotation | Previews Generated | Use For |
|---|---|---|
| `@PreviewLightDark` | Light + Dark (via `uiMode`) | Components (atoms, molecules, organisms) |
| `@PreviewDevices` | Phone (411x891dp) + Tablet (1280x800dp) | Full-screen views and screens |

```kotlin
// Component preview (light + dark)
@PreviewLightDark
@Composable
private fun ButtonPreview() {
    FlowTheme {
        Button(text = "Click me", onClick = {})
    }
}

// View preview (light + dark + phone + tablet = 4 previews)
@PreviewLightDark
@PreviewDevices
@Composable
private fun ErrorViewPreview() {
    FlowTheme {
        ErrorView(title = "Oops", message = "Try again", retryText = "Retry", onRetry = {})
    }
}
```

## Adding a New Component

1. Create the composable in the appropriate `atom/`, `molecule/`, or `organism/` package
2. Add a `@PreviewLightDark` preview (add `@PreviewDevices` for full-screen views)
3. Create a showcase screen in `:apps:showcase`
4. Add a Roborazzi screenshot test (see [Screenshot Testing](screenshot-testing.md))
5. Run `./gradlew :design-system:recordRoborazziDebug` to generate the baseline
