package com.trinaldi.writeon.domain.model

sealed class ApiError {
    object Unauthorized : ApiError()
    data class Generic(val message: String) : ApiError()
}