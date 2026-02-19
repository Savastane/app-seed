package com.boxcity.app.platform

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun PlatformQrScanner(
    modifier: Modifier = Modifier,
    onQrCodeScanned: (String) -> Unit,
    onError: (String) -> Unit,
)
