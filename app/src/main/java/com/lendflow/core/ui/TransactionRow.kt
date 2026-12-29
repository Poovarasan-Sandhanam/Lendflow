package com.lendflow.core.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.lendflow.R
import com.lendflow.core.designsystem.component.ListRow
import com.lendflow.core.model.Transaction

/** One transaction as a list row: money in is green with a "+", money out is plain. */
@Composable
fun TransactionRow(transaction: Transaction, modifier: Modifier = Modifier) {
    val incoming = transaction.amount > 0
    val icon = if (incoming) R.drawable.ic_arrow_down else R.drawable.ic_arrow_up
    val amount = (if (incoming) "+" else "") + kotlin.math.abs(transaction.amount).asMoney()
    ListRow(
        title = transaction.title,
        subtitle = transaction.date.asDayMonth(),
        icon = icon,
        trailingText = amount,
        trailingColor = if (incoming) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface,
        modifier = modifier,
    )
}
