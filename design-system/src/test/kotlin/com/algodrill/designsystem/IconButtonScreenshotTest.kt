package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.IconButton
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
class IconButtonScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default() {
        composeTestRule.setContent {
            FlowTheme {
                IconButton(
                    imageVector = Icons.Filled.Moon,
                    contentDescription = "Moon",
                    onClick = {},
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/IconButton_default.png")
    }

    @Test
    fun disabled() {
        composeTestRule.setContent {
            FlowTheme {
                IconButton(
                    imageVector = Icons.Filled.Moon,
                    contentDescription = "Moon",
                    onClick = {},
                    enabled = false,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/IconButton_disabled.png")
    }
}
