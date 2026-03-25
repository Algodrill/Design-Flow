# Core Modules

The `core` modules provide cross-cutting functionality reusable by feature modules and apps. They contain no business logic specific to any feature.

## `:core:navigation`

### Purpose

Centralize shared navigation transitions between the different `NavHost` instances in the application. Before extraction, animations were duplicated in `MainActivity.kt` and `ConcertNavigation.kt`.

### Contents

```
core/navigation/src/main/kotlin/com/algodrill/navigation/
└── FlowNavTransitions.kt
```

### `FlowNavTransitions`

Singleton object exposing 4 transitions based on the design system's `Motion` tokens:

```kotlin
object FlowNavTransitions {
    val enterTransition: EnterTransition       // slide in from right + fade in
    val exitTransition: ExitTransition         // slide out to left (1/3) + fade out
    val popEnterTransition: EnterTransition    // slide in from left (1/3) + fade in
    val popExitTransition: ExitTransition      // slide out to right + fade out
}
```

All animations use `tween(Motion.MEDIUM)` (300ms) to ensure consistency with the design system.

### Usage

```kotlin
NavHost(
    navController = navController,
    startDestination = "home",
    enterTransition    = { FlowNavTransitions.enterTransition },
    exitTransition     = { FlowNavTransitions.exitTransition },
    popEnterTransition = { FlowNavTransitions.popEnterTransition },
    popExitTransition  = { FlowNavTransitions.popExitTransition },
) {
    composable("home") { /* ... */ }
}
```

### Dependencies

```
:core:navigation → :design-system   (for Motion tokens)
                 → navigation-compose (api, transitive to consumers)
                 → compose-ui, compose-bom
```

Consumers (`:apps:app`, `:features:concerts`) do not need to declare `navigation-compose` — it is exposed via `api()`.

---

## `:core:datastore`

### Purpose

Provide shared DataStore infrastructure and app-wide preferences (theme). Feature-specific preferences (e.g., `FilterPreferences` for concerts) remain in their own module.

### Contents

```
core/datastore/src/main/kotlin/com/algodrill/datastore/
├── ThemePreferences.kt       # ThemeMode enum + ThemePreferences class
└── di/
    └── DataStoreModule.kt    # Hilt module providing DataStore<Preferences>
```

### `ThemeMode`

```kotlin
enum class ThemeMode {
    SYSTEM,  // Follow system theme
    LIGHT,   // Force light mode
    DARK     // Force dark mode
}
```

### `ThemePreferences`

Encapsulates reading/writing the theme mode in DataStore:

```kotlin
@Singleton
class ThemePreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {
    val themeMode: Flow<ThemeMode>             // Observe the current mode
    suspend fun setThemeMode(mode: ThemeMode)  // Persist the choice
}
```

### `DataStoreModule`

Hilt module that provides the singleton `DataStore<Preferences>` instance:

```kotlin
@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    @Provides @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences>
}
```

This module is automatically discovered by Hilt at compile-time through the dependency graph of `:apps:app`.

### How It Works

```mermaid
graph TD
    DSM["DataStoreModule<br/>(:core:datastore)"] -->|provides| DS["DataStore&lt;Preferences&gt;"]
    DS -->|injected into| TP["ThemePreferences<br/>(:core:datastore)"]
    DS -->|injected into| FP["FilterPreferences<br/>(:features:concerts)"]
    TP -->|injected into| MA["MainActivity<br/>(:apps:app)"]
    TP -->|injected into| SVM["SettingsViewModel<br/>(:apps:app)"]
```

The `DataStore<Preferences>` instance is unique (singleton) and shared between `ThemePreferences` and `FilterPreferences`. The physical file is `settings.preferences_pb` in the app's data directory.

### Dependencies

```
:core:datastore → datastore-preferences (api, transitive)
                → hilt-android, hilt-compiler (for the @Module)
```

### Tests

```
core/datastore/src/test/kotlin/com/algodrill/datastore/
└── ThemePreferencesTest.kt   # 4 unit tests
```

Covered tests:
- Default mode = `SYSTEM`
- Persisting `DARK`
- Persisting `LIGHT`
- Reverting to `SYSTEM` after a change

Tests use `PreferenceDataStoreFactory.create()` with a `TemporaryFolder` to isolate each test.

---

## Why This Separation?

| Criterion | `:core:datastore` | `FilterPreferences` (`:features:concerts`) |
|-----------|-------------------|---------------------------------------------|
| Scope | App-wide (theme) | Feature-specific (genre, location) |
| Depends on domain models? | No (`ThemeMode` is generic) | Yes (`Genre`, `LocationFilter`) |
| Consumers | `MainActivity`, `SettingsViewModel` | `ConcertViewModel` only |

`FilterPreferences` stays in `:features:concerts` because it depends on `Genre` and `LocationFilter`, domain models specific to the feature. Moving it to `:core:datastore` would create reverse coupling.

## Adding a New Core Module

1. Create `core/<name>/build.gradle.kts` with the `android-library` plugin
2. Create `core/<name>/src/main/AndroidManifest.xml` (empty `<manifest />` file)
3. Add `include(":core:<name>")` to `settings.gradle.kts`
4. Expose the main dependency via `api()` to avoid duplication in consumers
5. Document in this file
