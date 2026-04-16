package com.uqlab.freshhabit.presentation.habits

import com.uqlab.freshhabit.data.model.Habit

data class HabitListUiState(
    val habits: List<Habit> = emptyList()
) {
    val completedCount: Int
        get() = habits.count { it.completedToday }
}
