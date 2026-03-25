<h1 align="center">Shows Flow</h1>

<p align="center">
  <strong>Concert discovery app built with Jetpack Compose, Atomic Design, and Clean Architecture.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.3.0-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-BOM_2026.01-4285F4?logo=jetpackcompose&logoColor=white" alt="Compose" />
  <img src="https://img.shields.io/badge/Min_SDK-26-34A853" alt="Min SDK" />
  <img src="https://img.shields.io/badge/AGP-9.0.0-3DDC84?logo=android&logoColor=white" alt="AGP" />
</p>

<p align="center">
  <img src="docs/resources/demo.gif" alt="Demo" width="280" />
</p>

<p align="center">
  <img src="docs/resources/views.jpg" alt="App screens overview" width="100%" />
</p>

---

## Architecture

```mermaid
graph TD
    APP[":apps:app"] --> CONCERTS[":features:concerts"]
    APP --> DS[":design-system"]
    APP --> NAV[":core:navigation"]
    APP --> STORE[":core:datastore"]
    CONCERTS --> DS
    CONCERTS --> NAV
    NAV --> DS
    SHOWCASE[":apps:showcase"] --> DS
```

| Module | Description |
|--------|-------------|
| `:design-system` | Atomic design components, tokens, and theme |
| `:core:navigation` | Shared navigation transitions |
| `:core:datastore` | DataStore provider + theme preferences |
| `:features:concerts` | Concert listing feature (Setlist.fm, Deezer, Bandsintown) |
| `:apps:app` | Main production app |
| `:apps:showcase` | Interactive component catalog |

## Design System

Custom `FlowTheme` with zero-Material foundation components (`Surface`, `Text`, `Icon`).

**Identity:** Deep black `#0E0E0E` in dark mode, pure white `#FFFFFF` in light mode.

| | |
|---|---|
| **Atoms** | Button, Card, Checkbox, CircleIconButton, CircularProgress, Divider, FilterChip, Icon, IconButton, Image, RadioButton, Surface, Tab, Text, TextButton |
| **Molecules** | ConcertCard, CheckboxTextView, RadioButtonTextView, SearchBar, SuggestionItem |
| **Organisms** | ConcertList, EmptyView, ErrorView, Scaffold, TabRow, TopAppBar |
| **Tokens** | Colors, Elevation, Icons, Motion, Opacity, Radius, Space, Typography |

> See [full documentation](docs/index.md) for the component catalog, token reference, and more.

## Getting Started

**Prerequisites:** Android Studio Meerkat (2025.1)+, JDK 17, Min SDK 26

```bash
# Build
./gradlew assembleDebug

# Run all tests
./gradlew test
```

## Testing

### Screenshot Tests

Visual regression testing with [Roborazzi](https://github.com/takahirom/roborazzi) (Robolectric-based, no emulator needed).

```bash
./gradlew :design-system:recordRoborazziDebug    # Record baselines
./gradlew :design-system:verifyRoborazziDebug    # Verify (fail on diff)
./gradlew :design-system:compareRoborazziDebug   # Generate comparison images
```

Screenshot diffs are automatically posted on PRs via GitHub Actions.

## Tech Stack

| Category | Stack |
|----------|-------|
| **Language** | Kotlin 2.3.0 |
| **UI** | Jetpack Compose (BOM 2026.01.01) + Material 3 |
| **DI** | Hilt + KSP |
| **Network** | Retrofit + kotlinx-serialization |
| **Image Loading** | Coil 3 |
| **Persistence** | DataStore Preferences |
| **Unit Testing** | JUnit 4 + MockK + Turbine + Coroutines Test |
| **Screenshot Testing** | Roborazzi 1.59.0 |
| **CI** | GitHub Actions |

## Documentation

| | |
|---|---|
| [Getting Started](docs/getting-started.md) | Prerequisites, build commands, conventions |
| [Architecture](docs/architecture.md) | Module graph, Clean Architecture, navigation, DI |
| [Design System](docs/design-system.md) | Components, tokens, preview annotations |
| [Component Styles](docs/component-styles.md) | Style + Variants pattern |
| [Adaptive Layout](docs/adaptive-layout.md) | Responsive layout with `adaptiveValue()` |
| [Concerts Feature](docs/concerts-feature.md) | APIs, domain models, data flow |
| [Screenshot Testing](docs/screenshot-testing.md) | Roborazzi setup and workflow |
| [CI/CD](docs/ci-cd.md) | GitHub Actions pipelines |
| [Showcase App](docs/showcase-app.md) | Interactive component catalog |
