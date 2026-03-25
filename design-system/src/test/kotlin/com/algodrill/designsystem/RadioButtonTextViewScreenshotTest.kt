package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.molecule.RadioButtonTextView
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
class RadioButtonTextViewScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun selectedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButtonTextView(
                    text = "Option A",
                    selected = true,
                    enabled = true,
                    onSelectedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButtonTextView_selected_enabled.png")
    }

    @Test
    fun unselectedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButtonTextView(
                    text = "Option A",
                    selected = false,
                    enabled = true,
                    onSelectedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButtonTextView_unselected_enabled.png")
    }

    @Test
    fun selectedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButtonTextView(
                    text = "Option A",
                    selected = true,
                    enabled = false,
                    onSelectedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButtonTextView_selected_disabled.png")
    }

    @Test
    fun unselectedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                RadioButtonTextView(
                    text = "Option A",
                    selected = false,
                    enabled = false,
                    onSelectedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/RadioButtonTextView_unselected_disabled.png")
    }
}
