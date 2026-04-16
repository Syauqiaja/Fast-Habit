package com.uqlab.freshhabit.data.model

data class Habit(
    val id: String,
    val name: String,
    val streak: Int,
    val completedToday: Boolean
)
