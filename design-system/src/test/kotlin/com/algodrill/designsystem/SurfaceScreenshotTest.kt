package com.algodrill.designsystem

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Surface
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
class SurfaceScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default() {
        composeTestRule.setContent {
            FlowTheme {
                Surface {
                    Text(
                        text = "Surface content",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Surface_default.png")
    }

    @Test
    fun elevation() {
        composeTestRule.setContent {
            FlowTheme {
                Surface(
                    shadowElevation = FlowTheme.elevation.high,
                    tonalElevation = FlowTheme.elevation.medium,
                ) {
                    Text(
                        text = "Elevated surface",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Surface_elevation.png")
    }
}
