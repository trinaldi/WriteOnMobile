package com.trinaldi.writeon.ui.day

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trinaldi.writeon.data.repository.DayRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DayViewModel(
    private val repository: DayRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DayUiState())
    val uiState = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            repository.getDays().fold(

                onSuccess = { days ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        days = days
                    )
                },

                onFailure = { throwable ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = throwable.message
                    )
                }
            )
        }
    }
}