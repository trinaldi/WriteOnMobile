package com.trinaldi.writeon.data.remote.dto

data class LoginResponseDto(
    val data: Data?
) {
    data class Data(
        val loginUser: LoginUser
    )

    data class LoginUser(
        val token: String,
        val userId: String
    )
}
