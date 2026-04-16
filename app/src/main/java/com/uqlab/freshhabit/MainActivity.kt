package com.uqlab.freshhabit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.uqlab.freshhabit.presentation.habits.HabitListScreen
import com.uqlab.freshhabit.presentation.habits.HabitListUiState
import com.uqlab.freshhabit.presentation.habits.HabitListViewModel
import com.uqlab.freshhabit.ui.theme.FreshHabitTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FreshHabitTheme {
                HabitListRoute()
            }
        }
    }
}

@Composable
fun HabitListRoute(
    habitListViewModel: HabitListViewModel = hiltViewModel()
) {
    val uiState = habitListViewModel.uiState.collectAsStateWithLifecycle()
    HabitListScreen(
        uiState = uiState.value,
        onHabitCheckedChange = habitListViewModel::onHabitCheckedChange
    )
}

@Preview(showBackground = true)
@Composable
fun HabitListRoutePreview() {
    FreshHabitTheme {
        HabitListScreen(
            uiState = HabitListUiState(),
            onHabitCheckedChange = {}
        )
    }
}
