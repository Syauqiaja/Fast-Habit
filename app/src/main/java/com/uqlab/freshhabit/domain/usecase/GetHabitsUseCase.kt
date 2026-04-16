package com.uqlab.freshhabit.domain.usecase

import com.uqlab.freshhabit.data.model.Habit
import com.uqlab.freshhabit.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHabitsUseCase @Inject constructor(
    private val habitRepository: HabitRepository
) {
    operator fun invoke(): Flow<List<Habit>> = habitRepository.getHabitsStream()
}
