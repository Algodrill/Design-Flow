package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.Text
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
class TextScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun extraBold() {
        composeTestRule.setContent {
            FlowTheme {
                Text(
                    text = "ExtraBold Text",
                    style = FlowTheme.typography.Main.medium.extraBold,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Text_extraBold.png")
    }

    @Test
    fun regular() {
        composeTestRule.setContent {
            FlowTheme {
                Text(
                    text = "Regular Text",
                    style = FlowTheme.typography.Main.medium.regular,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Text_regular.png")
    }

    @Test
    fun light() {
        composeTestRule.setContent {
            FlowTheme {
                Text(
                    text = "Light Text",
                    style = FlowTheme.typography.Main.medium.light,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Text_light.png")
    }
}
