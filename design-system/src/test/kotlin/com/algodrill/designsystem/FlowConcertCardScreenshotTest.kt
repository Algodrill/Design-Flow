package com.algodrill.designsystem

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.molecule.ConcertCard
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
class FlowConcertCardScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                ConcertCard(
                    artistName = "Daft Punk",
                    datetime = java.time.LocalDate.of(2026, 3, 15),
                    venue = "Stade de France",
                    artistImage = ColorPainter(Color(0xFF6650A4)),
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowConcertCard_default_light.png")
    }

    @Test
    fun default_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                ConcertCard(
                    artistName = "Daft Punk",
                    datetime = java.time.LocalDate.of(2026, 3, 15),
                    venue = "Stade de France",
                    artistImage = ColorPainter(Color(0xFF6650A4)),
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowConcertCard_default_dark.png")
    }

    @Test
    fun long_text_light() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = false) {
                ConcertCard(
                    artistName = "The Red Hot Chili Peppers",
                    datetime = java.time.LocalDate.of(2026, 9, 28),
                    venue = "AccorHotels Arena, Paris",
                    artistImage = ColorPainter(Color(0xFFB3261E)),
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowConcertCard_long_text_light.png")
    }

    @Test
    fun long_text_dark() {
        composeTestRule.setContent {
            FlowTheme(isDarkTheme = true) {
                ConcertCard(
                    artistName = "The Red Hot Chili Peppers",
                    datetime = java.time.LocalDate.of(2026, 9, 28),
                    venue = "AccorHotels Arena, Paris",
                    artistImage = ColorPainter(Color(0xFFB3261E)),
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/FlowConcertCard_long_text_dark.png")
    }
}
