package com.example.shakeit.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shakeit.R
import com.example.shakeit.data.Decision
import com.example.shakeit.ui.components.ScreenTopBar
import com.example.shakeit.ui.theme.Ink
import com.example.shakeit.ui.theme.Muted
import com.example.shakeit.ui.theme.Purple
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    decisions: List<Decision>,
    onBack: () -> Unit,
    onClear: () -> Unit,
    onDelete: (Long) -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        ScreenTopBar(title = "History", onBack = onBack, onClear = onClear)

        // nothing saved yet, show a message instead of an empty list
        if (decisions.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No decisions yet",
                    color = Muted,
                    fontSize = 14.sp
                )
            }
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                // a short summary at the top: how many and which option comes up most
                SummaryBar(decisions)

                // one card for every decision
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(decisions, key = { it.id }) { decision ->
                        DecisionCard(decision, dateFormat.format(Date(decision.time))) { id ->
                            onDelete(id)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryBar(decisions: List<Decision>) {
    // remember: only count again when the list changes, not on every redraw
    val mostPicked = remember(decisions) {
        decisions.groupingBy { it.text }.eachCount().maxByOrNull { it.value }
    }

    Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
        Text(
            text = if (decisions.size == 1) "1 decision so far" else "${decisions.size} decisions so far",
            color = Ink,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
        if (mostPicked != null) {
            Text(
                text = if (mostPicked.value == 1) {
                    "Most picked: ${mostPicked.key} (1 time)"
                } else {
                    "Most picked: ${mostPicked.key} (${mostPicked.value} times)"
                },
                modifier = Modifier.padding(top = 2.dp),
                color = Muted,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun DecisionCard(decision: Decision, time: String, onDelete: (Long) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Purple.copy(alpha = 0.12f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_target),
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = decision.text,
                    color = Ink,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = time,
                    color = Muted,
                    fontSize = 11.sp
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            // remove this one decision
            Text(
                text = "✕",
                modifier = Modifier
                    .clickable { onDelete(decision.id) }
                    .padding(8.dp),
                color = Muted,
                fontSize = 16.sp
            )
        }
    }
}
