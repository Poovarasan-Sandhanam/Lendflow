package com.lendflow.feature.apply

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lendflow.R
import com.lendflow.core.designsystem.component.InkTopBar
import com.lendflow.core.designsystem.component.PrimaryButton
import com.lendflow.core.designsystem.component.ProgressBar
import com.lendflow.core.designsystem.theme.BrandColors
import com.lendflow.core.designsystem.theme.LendFlowTheme
import com.lendflow.core.designsystem.theme.Spacing
import com.lendflow.core.model.monthlyRepayment
import com.lendflow.core.model.representativeApr

private const val FORM_STEPS = 3
private const val DECISION_STEP = FORM_STEPS

/**
 * Multi-step application. Steps are local state rather than separate routes: they share one
 * form, and Close should abandon the whole application in one go. Phase 5 turns this into an
 * explicit state machine in a ViewModel.
 */
@Composable
fun ApplyScreen(
    amount: Int,
    termMonths: Int,
    onClose: () -> Unit,
    onFinished: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var step by rememberSaveable { mutableIntStateOf(0) }
    var purpose by rememberSaveable { mutableStateOf<String?>(null) }
    var employment by rememberSaveable { mutableStateOf<String?>(null) }
    var income by rememberSaveable { mutableStateOf("") }
    var housing by rememberSaveable { mutableStateOf("") }
    var consent by rememberSaveable { mutableStateOf(false) }

    val apr = representativeApr(amount.toDouble())
    val monthly = monthlyRepayment(amount.toDouble(), apr, termMonths)

    BackHandler(enabled = step in 1 until DECISION_STEP) { step-- }

    if (step == DECISION_STEP) {
        DecisionContent(amount = amount, monthly = monthly, termMonths = termMonths, onDone = onFinished, modifier = modifier)
        return
    }

    val canContinue = when (step) {
        0 -> purpose != null
        1 -> employment != null && (income.toIntOrNull() ?: 0) > 0 && housing.toIntOrNull() != null
        else -> consent
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            Column(Modifier.background(BrandColors.Ink)) {
                InkTopBar(
                    title = "Step ${step + 1} of $FORM_STEPS",
                    onBack = onClose,
                    navigationIcon = R.drawable.ic_close,
                    navigationLabel = "Close",
                )
                ProgressBar(
                    progress = (step + 1f) / FORM_STEPS,
                    color = BrandColors.Mint,
                    trackColor = BrandColors.OnInk.copy(alpha = 0.15f),
                    height = 6.dp,
                    modifier = Modifier.padding(start = Spacing.md, end = Spacing.md, bottom = Spacing.md),
                )
            }
        },
        bottomBar = {
            Surface(color = MaterialTheme.colorScheme.surfaceContainerLowest, shadowElevation = 8.dp) {
                PrimaryButton(
                    text = if (step == FORM_STEPS - 1) "Submit application" else "Continue",
                    enabled = canContinue,
                    onClick = { step++ },
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(Spacing.md),
                )
            }
        },
    ) { innerPadding ->
        AnimatedContent(
            targetState = step,
            transitionSpec = {
                val forward = targetState > initialState
                slideInHorizontally { if (forward) it else -it } togetherWith slideOutHorizontally { if (forward) -it else it }
            },
            label = "step",
            modifier = Modifier.padding(innerPadding),
        ) { current ->
            Column(
                verticalArrangement = Arrangement.spacedBy(Spacing.md),
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(Spacing.md),
            ) {
                when (current) {
                    0 -> PurposeStep(selected = purpose, onSelect = { purpose = it })
                    1 -> AboutYouStep(
                        employment = employment,
                        onEmployment = { employment = it },
                        income = income,
                        onIncome = { income = it.filter(Char::isDigit).take(7) },
                        housing = housing,
                        onHousing = { housing = it.filter(Char::isDigit).take(6) },
                    )
                    else -> ReviewStep(
                        amount = amount,
                        termMonths = termMonths,
                        apr = apr,
                        monthly = monthly,
                        purpose = purpose.orEmpty(),
                        employment = employment.orEmpty(),
                        income = income,
                        consent = consent,
                        onConsent = { consent = it },
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ApplyScreenPreview() {
    LendFlowTheme {
        ApplyScreen(amount = 7_500, termMonths = 36, onClose = {}, onFinished = {})
    }
}
