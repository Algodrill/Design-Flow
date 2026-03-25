package com.algodrill.designsystem

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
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
class FlowSurfaceScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                Surface {
                    Text(
                        text = "Light Mode",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowSurface_default_light.png")
    }

    @Test
    fun default_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                Surface {
                    Text(
                        text = "Dark Mode",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowSurface_default_dark.png")
    }

    @Test
    fun rounded_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                Surface(
                    modifier = Modifier.padding(24.dp),
                ) {
                    Text(
                        text = "Rounded Light",
                        modifier = Modifier.padding(24.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowSurface_rounded_light.png")
    }

    @Test
    fun rounded_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                Surface(
                    modifier = Modifier.padding(24.dp),
                ) {
                    Text(
                        text = "Rounded Dark",
                        modifier = Modifier.padding(24.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowSurface_rounded_dark.png")
    }
}
