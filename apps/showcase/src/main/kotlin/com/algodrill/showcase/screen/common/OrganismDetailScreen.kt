package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import com.algodrill.showcase.screen.organism.FlowConcertListShowcase
import com.algodrill.showcase.screen.organism.PrimaryTabRowShowcase
import com.algodrill.showcase.screen.organism.ScaffoldShowcase
import com.algodrill.showcase.screen.organism.TopAppBarShowcase

@Composable
fun OrganismDetailScreen(organismName: String) {
    when (organismName) {
        "TopAppBar" -> TopAppBarShowcase()
        "Scaffold" -> ScaffoldShowcase()
        "PrimaryTabRow" -> PrimaryTabRowShowcase()
        "ConcertList" -> FlowConcertListShowcase()
    }
}
