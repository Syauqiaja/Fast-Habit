package com.uqlab.freshhabit.di

import com.uqlab.freshhabit.data.repository.InMemoryHabitRepository
import com.uqlab.freshhabit.domain.repository.HabitRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HabitRepositoryModule {

	@Binds
	@Singleton
	abstract fun bindHabitRepository(
		implementation: InMemoryHabitRepository
	): HabitRepository
}

