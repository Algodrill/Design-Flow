# Screenshot Testing with Roborazzi

## Overview

We use [Roborazzi](https://github.com/takahirom/roborazzi) for screenshot testing. It runs on the JVM via Robolectric (no emulator needed), captures composable screenshots, and can compare them against baselines to detect visual regressions.

## Setup

### Dependencies (`design-system/build.gradle.kts`)

```kotlin
plugins {
    alias(libs.plugins.roborazzi)
}

android {
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            all {
                it.systemProperties["robolectric.pixelCopyRenderMode"] = "hardware"
            }
        }
    }
}

dependencies {
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.roborazzi)
    testImplementation(libs.roborazzi.compose)
    testImplementation(platform(libs.androidx.compose.bom))
    testImplementation(libs.androidx.compose.ui.test.junit4)
    testImplementation(libs.androidx.compose.ui.test.manifest)  // Required for ComponentActivity in library modules
}
```

### Robolectric config (`design-system/src/test/resources/robolectric.properties`)

```
sdk=35
```

## Writing a Screenshot Test

Test files are in `design-system/src/test/kotlin/com/algodrill/designsystem/`.

### Template

```kotlin
package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.theme.FlowTheme
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w400dp-h800dp-xxhdpi")
class MyComponentScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default() {
        composeTestRule.setContent {
            FlowTheme {
                MyComponent(/* params */)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/MyComponent_default.png")
    }
}
```

### Key annotations

| Annotation | Purpose |
|------------|---------|
| `@RunWith(RobolectricTestRunner::class)` | Run on JVM with Robolectric |
| `@GraphicsMode(GraphicsMode.Mode.NATIVE)` | Use native graphics for accurate rendering |
| `@Config(qualifiers = "w400dp-h800dp-xxhdpi")` | Simulate a Pixel 5-like device |

### Naming convention

Screenshot files: `ComponentName_variant.png`

Examples: `Checkbox_checked_enabled.png`, `TopAppBar_withActions.png`, `Text_extraBold.png`

## Existing Tests

| Test File | Component | Variants |
|-----------|-----------|----------|
| `TextScreenshotTest` | Text | extraBold, regular, light |
| `IconScreenshotTest` | Icon | default, colors |
| `IconButtonScreenshotTest` | IconButton | default, disabled |
| `CheckboxScreenshotTest` | Checkbox | checked/unchecked x enabled/disabled |
| `RadioButtonScreenshotTest` | RadioButton | selected/unselected x enabled/disabled |
| `CircularProgressScreenshotTest` | CircularProgress | default |
| `CardScreenshotTest` | Card | default, customColors |
| `SurfaceScreenshotTest` | Surface | default, elevation |
| `CheckboxTextViewScreenshotTest` | CheckboxTextView | checked/unchecked x enabled/disabled |
| `RadioButtonTextViewScreenshotTest` | RadioButtonTextView | selected/unselected x enabled/disabled |
| `TopAppBarScreenshotTest` | TopAppBar | withNav, withoutNav, withActions |
| `ScaffoldScreenshotTest` | Scaffold | withTopBar |

**Total: 12 test files, 32 screenshot tests**

## Gradle Commands

```bash
# Record baselines (generates/overwrites PNGs in src/test/screenshots/)
./gradlew :design-system:recordRoborazziDebug

# Verify against baselines (fails if any diff detected)
./gradlew :design-system:verifyRoborazziDebug

# Compare and generate diff images (does not fail, produces _compare.png files)
./gradlew :design-system:compareRoborazziDebug
```

## Workflow

1. **Adding a new component:** write the test, run `recordRoborazziDebug`, commit the baseline PNGs
2. **Modifying a component:** run `verifyRoborazziDebug` to check for regressions
3. **Intentional visual change:** run `recordRoborazziDebug` to update baselines, commit the new PNGs
4. **CI on PRs:** automated comparison via GitHub Actions (see [CI/CD](ci-cd.md))

## Important Notes

- `ui-test-manifest` is required as a `testImplementation` in library modules to register `ComponentActivity` for Robolectric
- Baselines (`src/test/screenshots/*.png`) are committed to the repo
- `_compare.png` and `_actual.png` files are NOT committed (CI artifacts only)
