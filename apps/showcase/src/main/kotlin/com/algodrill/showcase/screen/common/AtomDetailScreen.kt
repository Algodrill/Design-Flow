package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import com.algodrill.showcase.screen.atom.CardShowcase
import com.algodrill.showcase.screen.atom.CheckboxShowcase
import com.algodrill.showcase.screen.atom.CircularProgressShowcase
import com.algodrill.showcase.screen.atom.FlowSurfaceShowcase
import com.algodrill.showcase.screen.atom.FlowTextShowcase
import com.algodrill.showcase.screen.atom.ButtonShowcase
import com.algodrill.showcase.screen.atom.IconButtonShowcase
import com.algodrill.showcase.screen.atom.IconShowcase
import com.algodrill.showcase.screen.atom.ImageShowcase
import com.algodrill.showcase.screen.atom.RadioButtonShowcase
import com.algodrill.showcase.screen.atom.SurfaceShowcase
import com.algodrill.showcase.screen.atom.TextShowcase

@Composable
fun AtomDetailScreen(atomName: String) {
    when (atomName) {
        "Text" -> TextShowcase()
        "FlowText" -> FlowTextShowcase()
        "Icon" -> IconShowcase()
        "IconButton" -> IconButtonShowcase()
        "Button" -> ButtonShowcase()
        "Checkbox" -> CheckboxShowcase()
        "RadioButton" -> RadioButtonShowcase()
        "CircularProgress" -> CircularProgressShowcase()
        "Card" -> CardShowcase()
        "Surface" -> SurfaceShowcase()
        "FlowSurface" -> FlowSurfaceShowcase()
        "Image" -> ImageShowcase()
    }
}
