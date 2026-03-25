package com.algodrill.designsystem.component.molecule

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Icon
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.token.icon.Icons
import com.algodrill.designsystem.component.token.icon.filled.Close
import com.algodrill.designsystem.component.token.icon.outlined.MagnifyingGlass
import com.algodrill.designsystem.component.token.motion.Motion
import com.algodrill.designsystem.theme.FlowTheme
import com.algodrill.designsystem.theme.adaptiveValue

/**
 * A search bar with an integrated suggestion dropdown.
 *
 * The dropdown appears directly below the input field as an overlay,
 * following the DockedSearchBar pattern used by Spotify, Google Maps, etc.
 *
 * @param query Current text in the search field.
 * @param onQueryChanged Called when the user types.
 * @param onClear Called when the clear button is tapped.
 * @param placeholder Hint text shown when query is empty.
 * @param isDropdownVisible Whether the suggestion dropdown is shown.
 * @param dropdownMaxHeight Maximum height of the dropdown before it scrolls.
 * @param dropdownContent Content to display inside the dropdown.
 */
@Composable
fun SearchBar(
    query: String,
    onQueryChanged: (String) -> Unit,
    onClear: () -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    isDropdownVisible: Boolean = false,
    dropdownMaxHeight: Dp = 400.dp,
    dropdownContent: @Composable ColumnScope.() -> Unit = {},
) {
    val iconSize = adaptiveValue(compact = 20.dp, medium = 22.dp, expanded = 24.dp)

    Column(modifier = modifier) {
        // ── Search input field ──────────────────────────────────────
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(FlowTheme.radius.l),
            color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.subtle),
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = FlowTheme.space.m,
                    vertical = FlowTheme.space.s,
                ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.s),
            ) {
                Icon(
                    imageVector = Icons.Outlined.MagnifyingGlass,
                    contentDescription = null,
                    tint = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                    modifier = Modifier.size(iconSize),
                )
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChanged,
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    textStyle = FlowTheme.typography.Main.small.regular.copy(
                        color = FlowTheme.colors.onSurface,
                    ),
                    cursorBrush = SolidColor(FlowTheme.colors.primary),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    decorationBox = { innerTextField ->
                        Box {
                            if (query.isEmpty()) {
                                Text(
                                    text = placeholder,
                                    style = FlowTheme.typography.Main.small.regular,
                                    color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                                )
                            }
                            innerTextField()
                        }
                    },
                )
                if (query.isNotEmpty()) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = null,
                        tint = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.high),
                        modifier = Modifier
                            .size(20.dp)
                            .clickable(onClick = onClear),
                    )
                }
            }
        }

        // ── Suggestion dropdown ─────────────────────────────────────
        AnimatedVisibility(
            visible = isDropdownVisible,
            enter = expandVertically(
                animationSpec = tween(Motion.MEDIUM),
                expandFrom = Alignment.Top,
            ),
            exit = shrinkVertically(
                animationSpec = tween(Motion.MEDIUM),
                shrinkTowards = Alignment.Top,
            ),
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = FlowTheme.space.xs)
                    .shadow(
                        elevation = FlowTheme.elevation.overlay,
                        shape = RoundedCornerShape(FlowTheme.radius.m),
                    ),
                shape = RoundedCornerShape(FlowTheme.radius.m),
            ) {
                Column(
                    modifier = Modifier
                        .heightIn(max = dropdownMaxHeight)
                        .verticalScroll(rememberScrollState()),
                    content = dropdownContent,
                )
            }
        }
    }
}
