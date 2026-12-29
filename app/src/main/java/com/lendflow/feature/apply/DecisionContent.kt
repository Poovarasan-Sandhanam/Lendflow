package com.lendflow.feature.apply

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lendflow.R
import com.lendflow.core.designsystem.component.InkGradient
import com.lendflow.core.designsystem.component.PrimaryButton
import com.lendflow.core.designsystem.theme.BrandColors
import com.lendflow.core.designsystem.theme.Spacing
import com.lendflow.core.ui.asMoney
import com.lendflow.core.ui.asWholeMoney
import kotlinx.coroutines.delay

@Composable
internal fun DecisionContent(
    amount: Int,
    monthly: Double,
    termMonths: Int,
    onDone: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // A short pause makes the simulated decision feel considered rather than instant.
    var deciding by rememberSaveable { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        if (deciding) {
            delay(1_600)
            deciding = false
        }
    }
    BackHandler(enabled = true) { if (!deciding) onDone() }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(InkGradient)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(Spacing.lg),
    ) {
        Spacer(Modifier.weight(1f))
        if (deciding) {
            CircularProgressIndicator(color = BrandColors.Mint, strokeWidth = 5.dp, modifier = Modifier.size(64.dp))
            Spacer(Modifier.height(Spacing.lg))
            Text("Checking your application…", color = BrandColors.OnInk, style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
            Spacer(Modifier.weight(1f))
        } else {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(112.dp)
                    .clip(CircleShape)
                    .background(BrandColors.Mint),
            ) {
                Icon(painterResource(R.drawable.ic_check), contentDescription = null, tint = BrandColors.OnMint, modifier = Modifier.size(56.dp))
            }
            Spacer(Modifier.height(Spacing.xl))
            Text("You're approved!", color = BrandColors.OnInk, style = MaterialTheme.typography.displaySmall, textAlign = TextAlign.Center)
            Spacer(Modifier.height(Spacing.md))
            Text(
                "${amount.toDouble().asWholeMoney()} over $termMonths months at ${monthly.asMoney()} a month. " +
                    "In the real world the money would land in your account within hours.",
                color = BrandColors.OnInkMuted,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.weight(1f))
            PrimaryButton("Back to home", onClick = onDone, onInk = true)
        }
    }
}
