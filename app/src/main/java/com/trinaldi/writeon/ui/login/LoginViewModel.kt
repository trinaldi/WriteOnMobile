package com.trinaldi.writeon.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trinaldi.writeon.data.local.TokenManager
import com.trinaldi.writeon.data.repository.AuthRepository
import com.trinaldi.writeon.domain.model.LoginResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }

    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }

    fun login(
        onSuccess: (LoginResult) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            authRepository.login(
                _uiState.value.email,
                _uiState.value.password
            ).onSuccess { result ->
                tokenManager.saveToken(result.token)
                _uiState.value = _uiState.value.copy(isLoading = false)
                onSuccess(result)
            }.onFailure { exception ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Error while logging in"
                )
            }
        }
    }
}
