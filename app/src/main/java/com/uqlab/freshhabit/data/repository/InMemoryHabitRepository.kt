package com.uqlab.freshhabit.data.repository

import com.uqlab.freshhabit.data.model.Habit
import com.uqlab.freshhabit.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryHabitRepository @Inject constructor() : HabitRepository {

    private val habitsState = MutableStateFlow(
        listOf(
            Habit(id = "drink-water", name = "Drink Water", streak = 3, completedToday = false),
            Habit(id = "morning-walk", name = "Morning Walk", streak = 5, completedToday = true),
            Habit(id = "read-20-min", name = "Read 20 Min", streak = 2, completedToday = false)
        )
    )

    override fun getHabitsStream(): Flow<List<Habit>> = habitsState.asStateFlow()

    override suspend fun toggleHabitCompletion(habitId: String) {
        habitsState.update { current ->
            current.map { habit ->
                if (habit.id != habitId) {
                    habit
                } else if (habit.completedToday) {
                    habit.copy(
                        completedToday = false,
                        streak = (habit.streak - 1).coerceAtLeast(0)
                    )
                } else {
                    habit.copy(
                        completedToday = true,
                        streak = habit.streak + 1
                    )
                }
            }
        }
    }
}
