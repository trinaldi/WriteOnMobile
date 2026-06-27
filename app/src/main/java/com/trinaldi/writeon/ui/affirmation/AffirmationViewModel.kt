package com.trinaldi.writeon.ui.affirmation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trinaldi.writeon.data.repository.AffirmationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AffirmationViewModel(
    private val affirmationRepository: AffirmationRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AffirmationUiState())
    val uiState = _uiState.asStateFlow()
    var showAddSheet = MutableStateFlow(false)
        private set

    fun openAddSheet() {
        showAddSheet.value = true
    }

    fun closeAddSheet() {
        showAddSheet.value = false
    }

    init {
        load()
    }
    fun load() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val result = affirmationRepository.getAffirmations()

            result
                .onSuccess { list ->
                    _uiState.value = _uiState.value.copy(
                        affirmations = list,
                        isLoading = false
                    )
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(
                        error = it.message,
                        isLoading = false
                    )
                }
        }
    }

    fun addAffirmation(body: String, author: String?) {
        viewModelScope.launch {
            val result = affirmationRepository.addAffirmation(body, author, true)

            result.onSuccess { newItem ->
                _uiState.value = _uiState.value.copy(
                    affirmations = _uiState.value.affirmations + listOf(newItem)
                )
            }
        }
    }

    fun toggleAffirmation(affirmationId: String) {
        viewModelScope.launch {
            val result = affirmationRepository.toggleAffirmation(affirmationId)

            result.onSuccess {
                load()
            }.onFailure {
                _uiState.value = _uiState.value.copy(
                    error = it.message
                )
            }
        }
    }
}
