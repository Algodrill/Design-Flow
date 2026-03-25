package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.algodrill.showcase.navigation.ShowcaseRoute

private val atomList = listOf(
    "Text",
    "FlowText",
    "Icon",
    "IconButton",
    "Button",
    "Checkbox",
    "RadioButton",
    "CircularProgress",
    "Card",
    "Surface",
    "FlowSurface",
    "Image",
)

@Composable
fun AtomsScreen(navController: NavController) {
    ShowcaseItemList(
        items = atomList,
        onItemClick = { navController.navigate(ShowcaseRoute.atomDetail(it)) },
    )
}
