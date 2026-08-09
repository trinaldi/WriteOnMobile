package com.trinaldi.writeon.data.remote.dto

data class LoginResponseDto(
    val data: Data?,
    val errors: List<GraphQLErrorDto>? = null
) {
    data class Data(
        val loginUser: LoginUser
    )

    data class LoginUser(
        val token: String,
        val userId: String
    )
}
