package com.trinaldi.writeon.data.remote.dto

data class LoginRequestDto(
    val query: String,
    val variables: Variables
) {
    data class Variables(
        val email: String,
        val password: String
    )
}
