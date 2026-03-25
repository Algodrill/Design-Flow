package com.algodrill.designsystem

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.IconButton
import com.algodrill.designsystem.component.organism.TopAppBar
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

@OptIn(ExperimentalMaterial3Api::class)
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w400dp-h800dp-xxhdpi")
class TopAppBarScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun withNavigation() {
        composeTestRule.setContent {
            FlowTheme {
                TopAppBar(
                    title = "Screen Title",
                    isNavigateUpEnabled = true,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/TopAppBar_withNav.png")
    }

    @Test
    fun withoutNavigation() {
        composeTestRule.setContent {
            FlowTheme {
                TopAppBar(
                    title = "Screen Title",
                    isNavigateUpEnabled = false,
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/TopAppBar_withoutNav.png")
    }

    @Test
    fun withActions() {
        composeTestRule.setContent {
            FlowTheme {
                TopAppBar(
                    title = "Screen Title",
                    isNavigateUpEnabled = true,
                    actions = {
                        IconButton(
                            imageVector = Icons.Filled.Moon,
                            contentDescription = "Moon",
                            onClick = {},
                        )
                    },
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/TopAppBar_withActions.png")
    }
}
