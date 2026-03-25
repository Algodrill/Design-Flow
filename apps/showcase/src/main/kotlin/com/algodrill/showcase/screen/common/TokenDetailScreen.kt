package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import com.algodrill.showcase.screen.token.color.ColorsScreen
import com.algodrill.showcase.screen.token.elevation.ElevationScreen
import com.algodrill.showcase.screen.token.icon.IconsScreen
import com.algodrill.showcase.screen.token.motion.MotionScreen
import com.algodrill.showcase.screen.token.opacity.OpacityScreen
import com.algodrill.showcase.screen.token.radius.RadiusScreen
import com.algodrill.showcase.screen.token.space.SpaceScreen
import com.algodrill.showcase.screen.token.typography.TypographyScreen

@Composable
fun TokenDetailScreen(tokenName: String) {
    when (tokenName) {
        "Color" -> ColorsScreen()
        "Typography" -> TypographyScreen()
        "Elevation" -> ElevationScreen()
        "Motion" -> MotionScreen()
        "Opacity" -> OpacityScreen()
        "Radius" -> RadiusScreen()
        "Space" -> SpaceScreen()
        "Icons" -> IconsScreen()
    }
}