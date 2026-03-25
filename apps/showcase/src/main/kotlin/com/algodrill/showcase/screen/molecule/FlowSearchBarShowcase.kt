package com.algodrill.showcase.screen.molecule

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.molecule.SearchBar
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.showcase.screen.common.ComponentSection

@Composable
fun FlowSearchBarShowcase(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ComponentSection(title = "Vide (placeholder)") {
                SearchBar(
                    query = "",
                    onQueryChanged = {},
                    onClear = {},
                    placeholder = "Rechercher un artiste...",
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
        item {
            ComponentSection(title = "Avec texte") {
                SearchBar(
                    query = "Daft Punk",
                    onQueryChanged = {},
                    onClear = {},
                    placeholder = "Rechercher un artiste...",
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
        item {
            ComponentSection(title = "Avec dropdown") {
                SearchBar(
                    query = "Daft",
                    onQueryChanged = {},
                    onClear = {},
                    placeholder = "Rechercher un artiste...",
                    modifier = Modifier.fillMaxWidth(),
                    isDropdownVisible = true,
                    dropdownContent = {
                        Text(
                            text = "Daft Punk",
                            style = FlowTheme.typography.Main.small.regular,
                            color = FlowTheme.colors.onSurface,
                            modifier = Modifier.padding(16.dp),
                        )
                        Text(
                            text = "Daft Punk Tribute",
                            style = FlowTheme.typography.Main.small.regular,
                            color = FlowTheme.colors.onSurface,
                            modifier = Modifier.padding(16.dp),
                        )
                    },
                )
            }
        }
        item {
            ComponentSection(title = "Interactif") {
                var query by remember { mutableStateOf("") }
                var showDropdown by remember { mutableStateOf(false) }
                val suggestions = listOf("Daft Punk", "Justice", "Air", "Phoenix")

                SearchBar(
                    query = query,
                    onQueryChanged = {
                        query = it
                        showDropdown = it.isNotEmpty()
                    },
                    onClear = {
                        query = ""
                        showDropdown = false
                    },
                    placeholder = "Tapez pour chercher...",
                    modifier = Modifier.fillMaxWidth(),
                    isDropdownVisible = showDropdown,
                    dropdownContent = {
                        suggestions
                            .filter { it.contains(query, ignoreCase = true) }
                            .forEach { suggestion ->
                                Text(
                                    text = suggestion,
                                    style = FlowTheme.typography.Main.small.regular,
                                    color = FlowTheme.colors.onSurface,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            query = suggestion
                                            showDropdown = false
                                        }
                                        .padding(16.dp),
                                )
                            }
                    },
                )
            }
        }
    }
}
