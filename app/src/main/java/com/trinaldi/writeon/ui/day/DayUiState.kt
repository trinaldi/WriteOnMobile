package com.trinaldi.writeon.ui.day

import com.trinaldi.writeon.domain.model.Day

data class DayUiState(
    val isLoading: Boolean = false,
    val days: List<Day> = emptyList(),
    val error: String? = null
)