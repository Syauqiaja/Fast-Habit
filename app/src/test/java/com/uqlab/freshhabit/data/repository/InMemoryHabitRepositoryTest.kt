package com.uqlab.freshhabit.data.repository

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InMemoryHabitRepositoryTest {

    @Test
    fun toggleHabitCompletion_updatesCheckedStateAndStreak() = runBlocking {
        val repository = InMemoryHabitRepository()
        val before = repository.getHabitsStream().first().first { it.id == "drink-water" }

        repository.toggleHabitCompletion("drink-water")

        val after = repository.getHabitsStream().first().first { it.id == "drink-water" }
        assertFalse(before.completedToday)
        assertTrue(after.completedToday)
        assertEquals(before.streak + 1, after.streak)
    }
}
