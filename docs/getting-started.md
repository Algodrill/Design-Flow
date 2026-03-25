# Getting Started

Guide to understanding, building, and contributing to the ShowsFlow project.

## Prerequisites

- **Android Studio** Meerkat (2025.1) or later
- **JDK 17** (used by Gradle and Robolectric)
- **Min SDK**: 26 (Android 8.0)

## Build

```bash
# Debug build of all apps
./gradlew assembleDebug

# Build only the main app
./gradlew :apps:app:assembleDebug

# Build the showcase
./gradlew :apps:showcase:assembleDebug
```

## Tests

```bash
# All unit tests
./gradlew test

# Tests for a specific module
./gradlew :core:datastore:test
./gradlew :features:concerts:test
./gradlew :apps:app:testDebugUnitTest

# Screenshot tests (design system)
./gradlew :design-system:recordRoborazziDebug    # Record baselines
./gradlew :design-system:verifyRoborazziDebug    # Verify (fail on diff)
./gradlew :design-system:compareRoborazziDebug   # Generate comparison images
```

## Project Structure

```
ShowsFlow/
├── apps/
│   ├── app/                  # Main app (ShowsFlow)
│   └── showcase/             # Component catalog
├── core/
│   ├── navigation/           # Shared navigation transitions
│   └── datastore/            # DataStore provider + ThemePreferences
├── design-system/            # Design system (tokens, atoms, molecules, organisms)
├── features/
│   └── concerts/             # Concerts feature (Clean Architecture)
├── docs/                    # Documentation (GitHub Pages)
├── gradle/
│   └── libs.versions.toml   # Version catalog (all dependencies)
├── build.gradle.kts          # Root build (plugins apply false)
└── settings.gradle.kts       # Module declarations
```

## Dependency Graph

```
:design-system              ← No project dependency (leaf)
:core:navigation          → :design-system
:core:datastore             ← No project dependency (leaf)
:features:concerts        → :design-system, :core:navigation
:apps:app                 → :design-system, :features:concerts, :core:navigation, :core:datastore
:apps:showcase            → :design-system
```

## Development Workflow

### Adding a Component to the Design System

1. Create the composable in `design-system/src/main/kotlin/.../component/atom|molecule|organism/`
2. Add a `@PreviewLightDark` preview (add `@PreviewDevices` for full-screen views)
3. Create a Roborazzi screenshot test (see [Screenshot Testing](screenshot-testing.md))
4. Record the baseline: `./gradlew :design-system:recordRoborazziDebug`
5. Create a showcase in `:apps:showcase`
6. Document in [Design System](design-system.md)

### Adding a Feature Module

1. Create `features/<name>/build.gradle.kts` with the `android-library` plugin
2. Create `features/<name>/src/main/AndroidManifest.xml`
3. Add `include(":features:<name>")` to `settings.gradle.kts`
4. Structure in layers: `data/`, `domain/`, `ui/`, `di/`
5. Add `implementation(project(":features:<name>"))` to `:apps:app`
6. Document in `docs/`

### Adding a Core Module

1. Create `core/<name>/build.gradle.kts`
2. Create `core/<name>/src/main/AndroidManifest.xml` (`<manifest />`)
3. Add `include(":core:<name>")` to `settings.gradle.kts`
4. Expose the main dependency via `api()` (not `implementation()`)
5. Document in [Core Modules](core-modules.md)

## Conventions

### Naming

| Element | Convention | Example |
|---------|------------|---------|
| Design system component | `Flow` prefix (complex components) | `FlowConcertCard`, `FlowSearchBar`, `FlowConcertList` |
| Screen | `Screen` suffix | `ConcertListScreen`, `SettingsScreen` |
| ViewModel | `ViewModel` suffix | `ConcertViewModel`, `SettingsViewModel` |
| UseCase | `UseCase` suffix | `SearchEventsUseCase` |
| Repository interface | `Repository` suffix | `ConcertRepository` |
| Repository implementation | `RepositoryImpl` suffix | `ConcertRepositoryImpl` |
| Hilt module | `Module` suffix | `ConcertModule`, `DataStoreModule` |
| Test | `Test` suffix | `ThemePreferencesTest` |
| Screenshot test | `ScreenshotTest` suffix | `FlowConcertCardScreenshotTest` |

### Strings

| File | Contents |
|------|---------|
| `strings.xml` | User-visible UI text |
| `strings_cd.xml` | Content descriptions (accessibility) |
| `strings_notranslatable.xml` | Non-translatable technical identifiers |

### Animations

Always use the design system's `Motion` constants:

```kotlin
Motion.SHORT   // 150ms — micro-interactions
Motion.MEDIUM  // 300ms — navigation transitions, open/close
Motion.LONG    // 500ms — complex entry animations
Motion.SHIMMER // 800ms — shimmer loading cycle
```

## Available Documentation

| File | Contents |
|------|---------|
| `architecture.md` | Dependency graph, Clean Architecture, navigation, state management, DI |
| `design-system.md` | Token and component catalog, addition guide |
| `core-modules.md` | `:core:navigation` and `:core:datastore` in detail |
| `concerts-feature.md` | Concerts feature: APIs, models, ViewModel, data flow |
| `showcase-app.md` | Showcase structure and navigation |
| `adaptive-layout.md` | Adaptive layout system for different screen sizes |
| `screenshot-testing.md` | Roborazzi: setup, writing tests, commands |
| `ci-cd.md` | GitHub Actions: screenshot comparison pipeline |
