package com.uqlab.freshhabit.presentation.habits

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.uqlab.freshhabit.data.model.Habit
import com.uqlab.freshhabit.ui.theme.FreshHabitTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitListScreen(
    uiState: HabitListUiState,
    onHabitCheckedChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Fresh Habit") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Today: ${uiState.completedCount}/${uiState.habits.size} done",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(uiState.habits, key = { it.id }) { habit ->
                    HabitRow(
                        habit = habit,
                        onHabitCheckedChange = onHabitCheckedChange
                    )
                }
            }
        }
    }
}

@Composable
private fun HabitRow(
    habit: Habit,
    onHabitCheckedChange: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = habit.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Streak: ${habit.streak} day(s)",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Checkbox(
                checked = habit.completedToday,
                onCheckedChange = { onHabitCheckedChange(habit.id) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HabitListScreenPreview() {
    FreshHabitTheme {
        HabitListScreen(
            uiState = HabitListUiState(
                habits = listOf(
                    Habit("drink-water", "Drink Water", 3, false),
                    Habit("morning-walk", "Morning Walk", 5, true)
                )
            ),
            onHabitCheckedChange = {}
        )
    }
}
