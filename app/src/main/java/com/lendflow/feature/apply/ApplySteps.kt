package com.lendflow.feature.apply

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lendflow.core.designsystem.component.DetailRow
import com.lendflow.core.designsystem.component.LendFlowCard
import com.lendflow.core.designsystem.theme.BrandColors
import com.lendflow.core.designsystem.theme.Spacing
import com.lendflow.core.ui.asMoney
import com.lendflow.core.ui.asWholeMoney

private val purposes = listOf("Car", "Home improvements", "Debt consolidation", "Wedding", "Holiday", "Something else")
private val employmentOptions = listOf("Full-time", "Part-time", "Self-employed", "Retired")

@Composable
private fun StepTitle(title: String, subtitle: String) {
    Column {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(Spacing.xs))
        Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
internal fun PurposeStep(selected: String?, onSelect: (String) -> Unit) {
    StepTitle("What's the loan for?", "This helps us find the right rate for you.")
    LendFlowCard(contentPadding = 0.dp) {
        purposes.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(selected = option == selected, onClick = { onSelect(option) }, role = Role.RadioButton)
                    .padding(horizontal = Spacing.md, vertical = Spacing.sm + Spacing.xs),
            ) {
                Text(option, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                RadioButton(selected = option == selected, onClick = null)
            }
        }
    }
}

@Composable
internal fun AboutYouStep(
    employment: String?,
    onEmployment: (String) -> Unit,
    income: String,
    onIncome: (String) -> Unit,
    housing: String,
    onHousing: (String) -> Unit,
) {
    StepTitle("About you", "Use made-up numbers. This is a simulation.")
    Text("Employment status", style = MaterialTheme.typography.titleMedium)
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        employmentOptions.chunked(2).forEach { pair ->
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                pair.forEach { option ->
                    FilterChip(
                        selected = option == employment,
                        onClick = { onEmployment(option) },
                        shape = CircleShape,
                        label = { Text(option, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BrandColors.Ink,
                            selectedLabelColor = BrandColors.OnInk,
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                    )
                }
            }
        }
    }
    OutlinedTextField(
        value = income,
        onValueChange = onIncome,
        label = { Text("Annual income before tax") },
        prefix = { Text("£") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
        value = housing,
        onValueChange = onHousing,
        label = { Text("Monthly rent or mortgage") },
        prefix = { Text("£") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
internal fun ReviewStep(
    amount: Int,
    termMonths: Int,
    apr: Double,
    monthly: Double,
    purpose: String,
    employment: String,
    income: String,
    consent: Boolean,
    onConsent: (Boolean) -> Unit,
) {
    StepTitle("Check your details", "Make sure everything looks right before you submit.")
    LendFlowCard {
        Text("Your loan", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = Spacing.sm))
        DetailRow("Amount", amount.toDouble().asWholeMoney())
        DetailRow("Term", "$termMonths months")
        DetailRow("Monthly repayment", monthly.asMoney())
        DetailRow("Representative APR", "$apr%")
        DetailRow("Total repayable", (monthly * termMonths).asMoney())
    }
    LendFlowCard {
        Text("About you", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = Spacing.sm))
        DetailRow("Purpose", purpose)
        DetailRow("Employment", employment)
        DetailRow("Annual income", (income.toDoubleOrNull() ?: 0.0).asWholeMoney())
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .toggleable(value = consent, onValueChange = onConsent, role = Role.Checkbox)
            .padding(vertical = Spacing.sm),
    ) {
        Checkbox(checked = consent, onCheckedChange = null)
        Spacer(Modifier.width(Spacing.sm))
        Text(
            "I understand this is a simulated application and no real credit check or loan will happen.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}
