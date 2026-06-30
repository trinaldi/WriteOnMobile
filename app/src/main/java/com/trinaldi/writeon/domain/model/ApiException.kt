package com.trinaldi.writeon.domain.model

class ApiException(val error: ApiError): Exception() {
    object Unauthorized : ApiError()
    data class Generic(val message: String) : ApiError()
}