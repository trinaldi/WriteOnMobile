package com.trinaldi.writeon.domain.model

data class LoginResult(
    val user: User,
    val token: String
)
