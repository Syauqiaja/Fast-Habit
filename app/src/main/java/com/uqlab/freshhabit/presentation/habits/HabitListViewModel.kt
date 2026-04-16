package com.uqlab.freshhabit.presentation.habits

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uqlab.freshhabit.domain.usecase.GetHabitsUseCase
import com.uqlab.freshhabit.domain.usecase.ToggleHabitCompletionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HabitListViewModel @Inject constructor(
    private val getHabitsUseCase: GetHabitsUseCase,
    private val toggleHabitCompletionUseCase: ToggleHabitCompletionUseCase
) : ViewModel() {


    val uiState: StateFlow<HabitListUiState> = getHabitsUseCase()
        .map { habits -> HabitListUiState(habits = habits) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HabitListUiState()
        )

    fun onHabitCheckedChange(habitId: String) {
        viewModelScope.launch {
            toggleHabitCompletionUseCase(habitId)
        }
    }
}
