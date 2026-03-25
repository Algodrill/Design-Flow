package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.RadioButton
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
class RadioButtonScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun selectedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButton(selected = true, enabled = true)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButton_selected_enabled.png")
    }

    @Test
    fun unselectedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButton(selected = false, enabled = true)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButton_unselected_enabled.png")
    }

    @Test
    fun selectedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButton(selected = true, enabled = false)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButton_selected_disabled.png")
    }

    @Test
    fun unselectedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButton(selected = false, enabled = false)
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButton_unselected_disabled.png")
    }
}
