package com.uqlab.freshhabit.domain.usecase

import com.uqlab.freshhabit.domain.repository.HabitRepository
import javax.inject.Inject

class ToggleHabitCompletionUseCase @Inject constructor(
    private val habitRepository: HabitRepository
) {
    suspend operator fun invoke(habitId: String) {
        habitRepository.toggleHabitCompletion(habitId)
    }
}
