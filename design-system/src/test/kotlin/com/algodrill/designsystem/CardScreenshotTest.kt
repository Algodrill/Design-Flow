package com.algodrill.designsystem

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.card.Card
import com.algodrill.designsystem.component.atom.card.style.CardStyle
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
class CardScreenshotTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun default() {
        composeTestRule.setContent {
            FlowTheme {
                Card {
                    Text(
                        text = "Card content",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Card_default.png")
    }

    @Test
    fun customColors() {
        composeTestRule.setContent {
            FlowTheme {
                Card(
                    style = CardStyle(
                        shape = RoundedCornerShape(12.dp),
                        containerColor = Color(0xFF6200EE),
                        contentColor = Color.White,
                    ),
                ) {
                    Text(
                        text = "Custom card",
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        composeTestRule.onRoot().captureRoboImage("src/test/screenshots/Card_customColors.png")
    }
}
