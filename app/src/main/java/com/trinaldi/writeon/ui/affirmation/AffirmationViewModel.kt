package com.trinaldi.writeon.ui.affirmation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trinaldi.writeon.data.local.TokenManager
import com.trinaldi.writeon.data.repository.AffirmationRepository
import com.trinaldi.writeon.domain.model.ApiError
import com.trinaldi.writeon.domain.model.ApiException
import com.trinaldi.writeon.ui.common.UiEvent
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AffirmationViewModel(
    private val affirmationRepository: AffirmationRepository,
    private val tokenManager: TokenManager,
) : ViewModel() {

    private val _events = MutableSharedFlow<UiEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    private val _uiState = MutableStateFlow(AffirmationUiState())
    val uiState = _uiState.asStateFlow()
    val events = _events.asSharedFlow()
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

            affirmationRepository.getAffirmations()
                .fold(
                    onSuccess = { affirmations ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            affirmations = affirmations
                        )
                    },
                    onFailure = { throwable ->
                        _uiState.value = _uiState.value.copy(isLoading = false)

                        handleError(throwable)
                    }
                )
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
    private fun handleError(throwable: Throwable) {
        if (throwable is ApiException) {
            when (throwable.error) {
                ApiError.Unauthorized -> logout()
                is ApiError.Generic -> showError(throwable.error.message)
                else -> {}
            }
        } else {
            showError(throwable.message ?: "Unknown error")
        }
    }

    private fun logout() {
        viewModelScope.launch {
            tokenManager.clearToken()

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                affirmations = emptyList(),
                error = "Session expired"
            )

            _events.emit(UiEvent.Logout)
        }
    }
    private fun showError(message: String) {
        _uiState.value = _uiState.value.copy(
            isLoading = false,
            error = message
        )
    }
}
