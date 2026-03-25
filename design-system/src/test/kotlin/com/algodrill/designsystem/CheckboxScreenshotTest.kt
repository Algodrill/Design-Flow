package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.Checkbox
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
class CheckboxScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun checkedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                Checkbox(checked = true, enabled = true)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Checkbox_checked_enabled.png")
    }

    @Test
    fun uncheckedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                Checkbox(checked = false, enabled = true)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Checkbox_unchecked_enabled.png")
    }

    @Test
    fun checkedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                Checkbox(checked = true, enabled = false)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Checkbox_checked_disabled.png")
    }

    @Test
    fun uncheckedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                Checkbox(checked = false, enabled = false)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Checkbox_unchecked_disabled.png")
    }
}
