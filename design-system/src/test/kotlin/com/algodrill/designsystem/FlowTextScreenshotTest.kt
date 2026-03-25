package com.algodrill.designsystem

import androidx.compose.foundation.layout.Column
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
class FlowTextScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                Surface {
                    Text(
                        text = "Default Light Text",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowText_default_light.png")
    }

    @Test
    fun default_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                Surface {
                    Text(
                        text = "Default Dark Text",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowText_default_dark.png")
    }

    @Test
    fun styles_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                Surface {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "ExtraBold",
                            style = FlowTheme.typography.Main.medium.extraBold,
                        )
                        Text(
                            text = "Regular",
                            style = FlowTheme.typography.Main.medium.regular,
                        )
                        Text(
                            text = "Light",
                            style = FlowTheme.typography.Main.medium.light,
                        )
                    }
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowText_styles_light.png")
    }

    @Test
    fun styles_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                Surface {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "ExtraBold",
                            style = FlowTheme.typography.Main.medium.extraBold,
                        )
                        Text(
                            text = "Regular",
                            style = FlowTheme.typography.Main.medium.regular,
                        )
                        Text(
                            text = "Light",
                            style = FlowTheme.typography.Main.medium.light,
                        )
                    }
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowText_styles_dark.png")
    }
}
