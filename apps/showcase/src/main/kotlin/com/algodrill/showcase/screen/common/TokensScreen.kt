package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.algodrill.showcase.navigation.ShowcaseRoute

private val tokenList = listOf("Color", "Typography", "Elevation", "Motion", "Opacity", "Radius", "Space", "Icons")

@Composable
fun TokensScreen(navController: NavController) {
    ShowcaseItemList(
        items = tokenList,
        onItemClick = { navController.navigate(ShowcaseRoute.tokenDetail(it)) },
    )
}
