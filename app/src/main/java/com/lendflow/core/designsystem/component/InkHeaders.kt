package com.lendflow.core.designsystem.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.lendflow.R
import com.lendflow.core.designsystem.theme.BrandColors
import com.lendflow.core.designsystem.theme.Spacing

/** The deep-ink gradient behind headers, heroes and full-screen brand moments. */
val InkGradient: Brush
    get() = Brush.verticalGradient(listOf(BrandColors.InkDeep, BrandColors.Ink, BrandColors.InkRaised))

/**
 * Ink top app bar used on every pushed screen, in both themes, so the status bar always
 * sits on dark ink (MainActivity fixes the status-bar icons to light).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InkTopBar(
    title: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    @DrawableRes navigationIcon: Int = R.drawable.ic_arrow_back,
    navigationLabel: String = "Back",
    actions: @Composable () -> Unit = {},
) {
    TopAppBar(
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(painterResource(navigationIcon), contentDescription = navigationLabel)
                }
            }
        },
        actions = { actions() },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BrandColors.Ink,
            titleContentColor = BrandColors.OnInk,
            navigationIconContentColor = BrandColors.OnInk,
            actionIconContentColor = BrandColors.OnInk,
        ),
        modifier = modifier,
    )
}

/**
 * Hero header with rounded bottom corners. Pads for the status bar itself, so place it at the
 * very top of a screen that has no top bar.
 */
@Composable
fun InkHero(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(InkGradient)
            .statusBarsPadding()
            .padding(horizontal = Spacing.lg, vertical = Spacing.md),
        content = content,
    )
}

/** Ink strip under the status bar, so scrolled content never shows behind light status icons. */
@Composable
fun StatusBarScrim(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .windowInsetsTopHeight(WindowInsets.statusBars)
            .background(BrandColors.InkDeep),
    )
}
