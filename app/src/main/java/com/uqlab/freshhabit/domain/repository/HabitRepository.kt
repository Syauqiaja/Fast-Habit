package com.uqlab.freshhabit.domain.repository

import com.uqlab.freshhabit.data.model.Habit
import kotlinx.coroutines.flow.Flow

interface HabitRepository {
    fun getHabitsStream(): Flow<List<Habit>>
    suspend fun toggleHabitCompletion(habitId: String)
}
