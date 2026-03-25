package com.algodrill.designsystem

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.organism.data.ConcertItem
import com.algodrill.designsystem.component.organism.ConcertList
import com.algodrill.designsystem.theme.FlowTheme
import com.github.takahirom.roborazzi.captureRoboImage
import java.time.LocalDate
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w400dp-h800dp-xxhdpi")
class FlowConcertListScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val sampleConcerts = listOf(
        ConcertItem("Daft Punk", LocalDate.of(2026, 3, 15), "Stade de France", ColorPainter(Color(0xFF6650A4))),
        ConcertItem("Justice", LocalDate.of(2026, 3, 22), "Olympia", ColorPainter(Color(0xFFD0BCFF))),
        ConcertItem("Air", LocalDate.of(2026, 4, 1), "Zenith Paris", ColorPainter(Color(0xFF625B71))),
    )

    @Test
    fun default_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ConcertList(concerts = sampleConcerts)
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowConcertList_default_light.png")
    }

    @Test
    fun default_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ConcertList(concerts = sampleConcerts)
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowConcertList_default_dark.png")
    }
}
