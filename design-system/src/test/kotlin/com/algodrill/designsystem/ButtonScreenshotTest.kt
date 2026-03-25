package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.button.Button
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
class ButtonScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                Button(text = "Button", onClick = {})
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Button_default_light.png")
    }

    @Test
    fun default_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                Button(text = "Button", onClick = {})
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Button_default_dark.png")
    }

    @Test
    fun disabled_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                Button(text = "Disabled", onClick = {}, enabled = false)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Button_disabled_light.png")
    }

    @Test
    fun disabled_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                Button(text = "Disabled", onClick = {}, enabled = false)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Button_disabled_dark.png")
    }
}
