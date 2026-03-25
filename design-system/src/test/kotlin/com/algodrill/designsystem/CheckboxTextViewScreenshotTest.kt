package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.molecule.CheckboxTextView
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
class CheckboxTextViewScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun checkedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                CheckboxTextView(
                    text = "I agree to the terms and conditions",
                    checked = true,
                    enabled = true,
                    onCheckedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/CheckboxTextView_checked_enabled.png")
    }

    @Test
    fun uncheckedEnabled() {
        composeTestRule.setContent {
            FlowTheme {
                CheckboxTextView(
                    text = "I agree to the terms and conditions",
                    checked = false,
                    enabled = true,
                    onCheckedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/CheckboxTextView_unchecked_enabled.png")
    }

    @Test
    fun checkedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                CheckboxTextView(
                    text = "I agree to the terms and conditions",
                    checked = true,
                    enabled = false,
                    onCheckedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/CheckboxTextView_checked_disabled.png")
    }

    @Test
    fun uncheckedDisabled() {
        composeTestRule.setContent {
            FlowTheme {
                CheckboxTextView(
                    text = "I agree to the terms and conditions",
                    checked = false,
                    enabled = false,
                    onCheckedChange = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/CheckboxTextView_unchecked_disabled.png")
    }
}
