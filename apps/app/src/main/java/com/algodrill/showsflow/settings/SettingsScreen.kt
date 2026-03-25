package com.algodrill.showsflow.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.algodrill.datastore.ThemeMode
import com.algodrill.showsflow.BuildConfig
import com.algodrill.showsflow.R
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.Text
import com.algodrill.designsystem.component.molecule.RadioButtonTextView
import com.algodrill.designsystem.component.organism.Scaffold
import com.algodrill.designsystem.component.organism.TopAppBar
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()

    SettingsContent(
        themeMode = themeMode,
        onThemeModeChanged = viewModel::onThemeModeChanged,
        onBack = onBack,
        modifier = modifier,
    )
}

@Composable
private fun SettingsContent(
    themeMode: ThemeMode,
    onThemeModeChanged: (ThemeMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = stringResource(R.string.settings_title),
                navigationIconContentDescription = stringResource(R.string.cd_back_button),
                onNavigationUpAction = onBack,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = FlowTheme.space.m),
        ) {
            Text(
                text = stringResource(R.string.settings_theme),
                style = FlowTheme.typography.Main.medium.extraBold,
            )

            Spacer(modifier = Modifier.padding(top = FlowTheme.space.s))

            Surface(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(
                        horizontal = FlowTheme.space.s,
                        vertical = FlowTheme.space.xs,
                    ),
                ) {
                    RadioButtonTextView(
                        text = stringResource(R.string.settings_theme_system),
                        selected = themeMode == ThemeMode.SYSTEM,
                        onSelectedChange = { onThemeModeChanged(ThemeMode.SYSTEM) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = FlowTheme.space.xs),
                    )
                    RadioButtonTextView(
                        text = stringResource(R.string.settings_theme_light),
                        selected = themeMode == ThemeMode.LIGHT,
                        onSelectedChange = { onThemeModeChanged(ThemeMode.LIGHT) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = FlowTheme.space.xs),
                    )
                    RadioButtonTextView(
                        text = stringResource(R.string.settings_theme_dark),
                        selected = themeMode == ThemeMode.DARK,
                        onSelectedChange = { onThemeModeChanged(ThemeMode.DARK) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = FlowTheme.space.xs),
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "${stringResource(R.string.settings_version)} ${BuildConfig.VERSION_NAME}",
                style = FlowTheme.typography.Main.small.regular,
                color = FlowTheme.colors.onSurface.copy(alpha = FlowTheme.opacity.medium),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = FlowTheme.space.l),
            )
        }
    }
}
