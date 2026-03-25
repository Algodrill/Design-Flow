package com.algodrill.designsystem

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.Icon
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.Moon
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
class IconScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default() {
        composeTestRule.setContent {
            FlowTheme {
                Icon(
                    imageVector = Icons.Filled.Moon,
                    contentDescription = null,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Icon_default.png")
    }

    @Test
    fun colors() {
        composeTestRule.setContent {
            FlowTheme {
                Icon(
                    imageVector = Icons.Filled.Moon,
                    contentDescription = null,
                    tint = Color.Red,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Icon_colors.png")
    }
}
