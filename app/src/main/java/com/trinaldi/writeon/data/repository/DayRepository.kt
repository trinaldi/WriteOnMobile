package com.trinaldi.writeon.data.repository

import com.trinaldi.writeon.domain.model.Day

interface DayRepository {
    suspend fun getDays(): Result<List<Day>>
}