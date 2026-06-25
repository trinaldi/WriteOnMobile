package com.trinaldi.writeon.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trinaldi.writeon.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository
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
        onSuccess: (String) -> Unit
    ) {
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            authRepository.login(
                _uiState.value.email,
                _uiState.value.password
            )
                .onSuccess { user ->
                    onSuccess(user.email)
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(
                        error = it.message
                    )
                }

            _uiState.value = _uiState.value.copy(
                isLoading = false
            )
        }
    }
}
