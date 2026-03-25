# Architecture

## Module Dependency Graph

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

### Module Roles

| Module | Role |
|--------|------|
| `:design-system` | Leaf module. Tokens, theme, atoms, molecules, organisms. Exposes `material3` via `api()`. |
| `:core:navigation` | Shared navigation transitions (`FlowNavTransitions`). Depends on `:design-system` for `Motion` tokens. Exposes `navigation-compose` via `api()`. |
| `:core:datastore` | App-wide DataStore provider (Hilt module) and `ThemePreferences` / `ThemeMode`. Exposes `datastore-preferences` via `api()`. |
| `:features:concerts` | Concert listing feature. Clean Architecture layers (data / domain / ui). |
| `:apps:app` | Production application. Composes all modules, provides Hilt entry point. |
| `:apps:showcase` | Interactive component catalog. Depends only on `:design-system`. |

### Transitive Dependency Strategy

Core modules expose their main library via `api()` so consumers don't duplicate dependency declarations:

| Module | `api()` dependency | Consumers save |
|--------|--------------------|----------------|
| `:core:navigation` | `navigation-compose` | `:apps:app`, `:features:concerts` |
| `:core:datastore` | `datastore-preferences` | `:apps:app` |
| `:design-system` | `material3` | All UI modules |

## Clean Architecture Layers

```mermaid
graph TD
    UI["UI Layer<br/>(Screens, ViewModels)"] --> DOMAIN["Domain Layer<br/>(UseCases, Models, Repository interfaces)"]
    DOMAIN --> DATA["Data Layer<br/>(Repository impls, APIs, DTOs)"]
    DATA --> SETLIST["Setlist.fm API"]
    DATA --> DEEZER["Deezer API"]
    DATA --> BIT["Bandsintown API"]
```

Each feature module follows this layered structure internally:

```
features/<feature>/src/main/kotlin/com/algodrill/<feature>/
├── data/           # Implementations (repository, API clients, DTOs)
│   ├── api/        # Retrofit interfaces
│   ├── model/      # API response data classes
│   └── repository/ # Repository implementations
├── di/             # Hilt modules
├── domain/         # Pure Kotlin (no Android/framework dependencies)
│   ├── model/      # Business entities
│   ├── repository/ # Repository interfaces
│   └── usecase/    # Use cases (one class per operation)
└── ui/             # Jetpack Compose screens + ViewModels
    └── component/  # Screen-specific composables
```

### Dependency Rule

Dependencies point **inward**: UI -> Domain -> Data. The domain layer has no framework dependency — it defines repository interfaces that the data layer implements. Hilt wires implementations to interfaces via `@Binds`.

## Navigation Architecture

### App-Level Navigation (`:apps:app`)

```mermaid
graph LR
    MAIN["main"] --> SETTINGS["settings"]
```

`MainActivity` hosts a `NavHost` with two destinations. The `"main"` route renders `ConcertNavHost` (from `:features:concerts`). The `"settings"` route renders `SettingsScreen`.

### Feature-Level Navigation (`:features:concerts`)

```mermaid
graph LR
    LIST["ConcertList"] --> ARTIST["ArtistDetail"]
    LIST --> VENUE["VenueDetail"]
    LIST --> CONCERT["ConcertDetail"]
    LIST --> SA_A["SeeAllArtists"]
    LIST --> SA_V["SeeAllVenues"]
    LIST --> SA_E["SeeAllEvents"]
    ARTIST --> CONCERT
    VENUE --> CONCERT
    SA_A --> ARTIST
    SA_V --> VENUE
    SA_E --> CONCERT
```

`ConcertNavHost` manages its own `NavController` with 7 routes defined in `ConcertRoute`.

### Shared Transitions

Both navigation hosts use `FlowNavTransitions` from `:core:navigation` for consistent slide + fade animations based on `Motion.MEDIUM` (300ms):

```kotlin
NavHost(
    enterTransition    = { FlowNavTransitions.enterTransition },
    exitTransition     = { FlowNavTransitions.exitTransition },
    popEnterTransition = { FlowNavTransitions.popEnterTransition },
    popExitTransition  = { FlowNavTransitions.popExitTransition },
)
```

## State Management

```mermaid
graph LR
    VM["ViewModel"] -->|"StateFlow<UiState>"| UI["Composable"]
    UI -->|"events (lambdas)"| VM
    VM -->|"suspend"| UC["UseCase"]
    UC -->|"suspend"| REPO["Repository"]
```

- **ViewModel** exposes a single `StateFlow<UiState>` (sealed interface with `Loading`, `Success`, `Error`).
- **Composables** collect state via `collectAsStateWithLifecycle()` and call ViewModel functions for user actions.
- **Use cases** encapsulate single business operations, injected via Hilt.
- **Debouncing** for search: `MutableSharedFlow` → `debounce(500ms)` → API call.

## Dependency Injection

Hilt is configured at every level:

| Scope | Location |
|-------|----------|
| `@HiltAndroidApp` | `ShowsFlowApplication` in `:apps:app` |
| `@AndroidEntryPoint` | `MainActivity` |
| `@HiltViewModel` | `ConcertViewModel`, `SettingsViewModel` |
| `@Module @InstallIn(SingletonComponent)` | `DataStoreModule` (`:core:datastore`), `ConcertModule` (`:features:concerts`) |
| `@Singleton` | `ThemePreferences`, `FilterPreferences`, Repository bindings, API instances |

### Module Discovery

Hilt aggregates `@Module` classes at compile time across all modules included by the app. `DataStoreModule` lives in `:core:datastore` but is discovered by `:apps:app` because `:apps:app` depends on `:core:datastore`.

## Build Configuration

- **Version Catalog:** `gradle/libs.versions.toml` centralizes all dependency versions.
- **Java Compatibility:** Java 11 across all modules.
- **Compose:** Enabled via `kotlin-compose` plugin (Kotlin 2.3.0 compiler integration).
- **KSP:** Used for Hilt annotation processing (replaces KAPT).
