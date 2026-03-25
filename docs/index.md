# ShowsFlow

ShowsFlow is a modularized Android application built with **Jetpack Compose** and **Kotlin**, following **Atomic Design** principles and **Clean Architecture**. The app displays concert listings from multiple music APIs with a custom design system.

## Tech Stack

| | |
|---|---|
| **Language** | Kotlin 2.3.0 |
| **UI** | Jetpack Compose (BOM 2026.01.01) + Material 3 |
| **Architecture** | Clean Architecture, MVVM |
| **DI** | Hilt + KSP |
| **Network** | Retrofit + kotlinx-serialization |
| **Image Loading** | Coil 3 |
| **Persistence** | DataStore Preferences |
| **Testing** | JUnit 4, MockK, Turbine, Roborazzi (screenshot) |
| **CI** | GitHub Actions |

## Module Structure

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
| [`:design-system`](design-system.md) | Atomic design components, tokens, and theme |
| [`:core:navigation`](core-modules.md) | Shared navigation transitions |
| [`:core:datastore`](core-modules.md) | DataStore provider + theme preferences |
| [`:features:concerts`](concerts-feature.md) | Concert listing feature (Setlist.fm, Deezer, Bandsintown) |
| `:apps:app` | Main production app |
| [`:apps:showcase`](showcase-app.md) | Interactive component catalog |

## Documentation

### Getting Started

- [**Getting Started**](getting-started.md) — Prerequisites, build commands, project structure, conventions

### Design System

- [**Design System**](design-system.md) — Token catalog, component reference, preview annotations
- [**Component Styles**](component-styles.md) — Style + Variants pattern (Button, Card, TextButton, FilterChip)
- [**Adaptive Layout**](adaptive-layout.md) — Responsive layout with `adaptiveValue()` and breakpoints

### Architecture

- [**Architecture**](architecture.md) — Module dependency graph, Clean Architecture, navigation, state management, DI
- [**Core Modules**](core-modules.md) — `:core:navigation` and `:core:datastore` in detail
- [**Concerts Feature**](concerts-feature.md) — APIs, domain models, ViewModel, data flow

### Testing & CI

- [**Screenshot Testing**](screenshot-testing.md) — Roborazzi setup, writing tests, Gradle commands
- [**CI/CD**](ci-cd.md) — GitHub Actions workflows for screenshot comparison

### Tools

- [**Showcase App**](showcase-app.md) — Interactive component catalog for designers and developers

## Quick Start

```bash
# Build
./gradlew assembleDebug

# Run all tests
./gradlew test

# Screenshot tests
./gradlew :design-system:recordRoborazziDebug   # Record baselines
./gradlew :design-system:verifyRoborazziDebug   # Verify (fail on diff)
```
