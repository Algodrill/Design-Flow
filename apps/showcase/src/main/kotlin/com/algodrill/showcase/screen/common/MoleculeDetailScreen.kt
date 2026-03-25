package com.algodrill.showcase.screen.common

import androidx.compose.runtime.Composable
import com.algodrill.showcase.screen.molecule.CheckboxTextViewShowcase
import com.algodrill.showcase.screen.molecule.FlowConcertCardShowcase
import com.algodrill.showcase.screen.molecule.FlowSearchBarShowcase
import com.algodrill.showcase.screen.molecule.RadioButtonTextViewShowcase

@Composable
fun MoleculeDetailScreen(moleculeName: String) {
    when (moleculeName) {
        "CheckboxTextView" -> CheckboxTextViewShowcase()
        "RadioButtonTextView" -> RadioButtonTextViewShowcase()
        "SearchBar" -> FlowSearchBarShowcase()
        "ConcertCard" -> FlowConcertCardShowcase()
    }
}
