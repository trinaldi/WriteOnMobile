package com.trinaldi.writeon.ui.common
sealed class UiEvent {
    object NavigateToLogin : UiEvent()
    object Logout : UiEvent()
}