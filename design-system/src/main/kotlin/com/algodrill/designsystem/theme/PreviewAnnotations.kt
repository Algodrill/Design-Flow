package com.algodrill.designsystem.theme

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/**
 * Generates two previews: one in light mode and one in dark mode.
 */
@Preview(
    name = "Light",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true,
    backgroundColor = 0xFFFFFFFF,
)
@Preview(
    name = "Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    backgroundColor = 0xFF1C1B1F,
)
annotation class PreviewLightDark

/**
 * Generates two previews: one at phone size (Compact) and one at tablet size (Expanded).
 */
@Preview(
    name = "Phone",
    device = "spec:width=411dp,height=891dp,dpi=420",
    showBackground = true,
)
@Preview(
    name = "Tablet",
    device = "spec:width=1280dp,height=800dp,dpi=240",
    showBackground = true,
)
annotation class PreviewDevices
