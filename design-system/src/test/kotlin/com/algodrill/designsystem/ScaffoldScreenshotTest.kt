package com.algodrill.designsystem

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.organism.Scaffold
import com.algodrill.designsystem.component.organism.TopAppBar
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
class ScaffoldScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun withTopBar() {
        composeTestRule.setContent {
            FlowTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = "Screen Title",
                            isNavigateUpEnabled = true,
                        )
                    },
                ) { paddingValues ->
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "Content")
                    }
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Scaffold_withTopBar.png")
    }
}
