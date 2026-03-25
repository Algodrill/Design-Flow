package com.algodrill.designsystem

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.CircularProgress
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
class CircularProgressScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default() {
        composeTestRule.setContent {
            FlowTheme {
                CircularProgress()
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/CircularProgress_default.png")
    }
}
