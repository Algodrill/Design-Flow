# Showcase App

The `:apps:showcase` application is an interactive catalog that allows designers and developers to preview every component and token from the design system in isolation.

## Purpose

- **Designers**: verify component rendering in both themes (light/dark)
- **Developers**: explore variants, copy signatures, understand parameters
- **QA**: validate components visually without navigating the main app

## Structure

```
apps/showcase/src/main/kotlin/com/algodrill/showcase/
├── MainActivity.kt                     # Entry point, host Activity
├── ShowcaseApp.kt                      # Root composable (theme + scaffold)
├── ShowcaseNavHost.kt                  # Navigation graph
├── navigation/
│   └── ShowcaseRoute.kt               # Routes and helpers
├── screen/
│   ├── HomeScreen.kt                  # Home screen (4 sections)
│   ├── common/                        # Generic screens
│   │   ├── TokensScreen.kt           # Token list
│   │   ├── TokenDetailScreen.kt      # Token detail
│   │   ├── AtomsScreen.kt            # Atom list
│   │   ├── AtomDetailScreen.kt       # Atom detail
│   │   ├── MoleculesScreen.kt        # Molecule list
│   │   ├── MoleculeDetailScreen.kt   # Molecule detail
│   │   ├── OrganismsScreen.kt        # Organism list
│   │   └── OrganismDetailScreen.kt   # Organism detail
│   ├── token/                         # Token showcases
│   │   ├── motion/MotionScreen.kt
│   │   ├── opacity/OpacityScreen.kt
│   │   └── icon/IconScreen.kt
│   ├── atom/                          # Atom showcases
│   │   ├── TextShowcase.kt
│   │   ├── ButtonShowcase.kt
│   │   ├── FlowSurfaceShowcase.kt
│   │   ├── FlowTextShowcase.kt
│   │   └── ImageShowcase.kt
│   ├── molecule/                      # Molecule showcases
│   │   ├── FlowConcertCardShowcase.kt
│   │   └── FlowSearchBarShowcase.kt
│   └── organism/                      # Organism showcases
│       └── FlowConcertListShowcase.kt
```

## Navigation

### Routes

```kotlin
object ShowcaseRoute {
    const val HOME             = "home"
    const val TOKENS           = "tokens"
    const val TOKEN_DETAIL     = "token/{name}"
    const val ATOMS            = "atoms"
    const val ATOM_DETAIL      = "atom/{name}"
    const val MOLECULES        = "molecules"
    const val MOLECULE_DETAIL  = "molecule/{name}"
    const val ORGANISMS        = "organisms"
    const val ORGANISM_DETAIL  = "organism/{name}"
}
```

### Navigation Flow

```mermaid
graph TD
    HOME["Home"] --> TOKENS["Tokens"]
    HOME --> ATOMS["Atoms"]
    HOME --> MOLECULES["Molecules"]
    HOME --> ORGANISMS["Organisms"]
    TOKENS --> TD["Token Detail<br/>(Color, Typography, ...)"]
    ATOMS --> AD["Atom Detail<br/>(Text, Icon, ...)"]
    MOLECULES --> MD["Molecule Detail<br/>(ConcertCard, ...)"]
    ORGANISMS --> OD["Organism Detail<br/>(ConcertList, ...)"]
```

### Home Screen

The `HomeScreen` displays 4 clickable sections:
- **Tokens** (8): Color, Typography, Elevation, Motion, Opacity, Radius, Space, Icons
- **Atoms** (12): Text, FlowText, Icon, IconButton, Button, Checkbox, RadioButton, CircularProgress, Card, Surface, FlowSurface, Image
- **Molecules** (4): CheckboxTextView, RadioButtonTextView, SearchBar, ConcertCard
- **Organisms** (4): ConcertList, TopAppBar, Scaffold, TabRow

### Detail Screens

Each detail screen renders the showcase corresponding to the selected component. Routing is dynamic: the `{name}` route parameter determines which showcase to display.

```kotlin
// AtomDetailScreen.kt
when (name) {
    "Text"    -> TextShowcase()
    "Button"  -> ButtonShowcase()
    "Image"   -> ImageShowcase()
    // ...
}
```

## Theme Toggle

The showcase has its own theme system (independent from `:core:datastore`) via an internal `ThemeViewModel`:

```kotlin
class ThemeViewModel : ViewModel() {
    val isDarkTheme: StateFlow<Boolean>
    fun toggleTheme()
}
```

A button in the `TopAppBar` allows toggling between light and dark themes to see component rendering in both modes.

## Dependencies

```
:apps:showcase → :design-system
```

The showcase does not depend on any feature module or core module. It only needs the design system.

## Adding a Showcase

1. Create a `<Component>Showcase.kt` file in the `screen/atom/`, `screen/molecule/`, or `screen/organism/` folder
2. Add the component name to the list in the corresponding screen (`AtomsScreen`, `MoleculesScreen`, etc.)
3. Add the `when` branch in the detail screen (`AtomDetailScreen`, etc.)
4. The showcase should display the component in several representative variants
