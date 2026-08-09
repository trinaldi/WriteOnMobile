package com.trinaldi.writeon.data.repository

import com.trinaldi.writeon.data.remote.dto.LoginRequestDto
import com.trinaldi.writeon.data.remote.ApiService
import com.trinaldi.writeon.domain.model.LoginResult
import com.trinaldi.writeon.domain.model.User

class RemoteAuthRepository(
    private val apiService: ApiService
) : AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): Result<LoginResult> {

        return try {

            val query = $$"""
                mutation LoginUser($email: String!, $password: String!) {
                  loginUser(input: {
                    email: $email,
                    password: $password
                  }) {
                    token
                    userId
                  }
                }
            """.trimIndent()

            val response = apiService.login(
                LoginRequestDto(
                    query = query,
                    variables = LoginRequestDto.Variables(
                        email = email,
                        password = password
                    )
                )
            )

            if (!response.errors.isNullOrEmpty()) {
                val errorMessage = response.errors.firstOrNull()?.message
                    ?: "Invalid credentials"
                return Result.failure(Exception(errorMessage))
            }

            val loginUser = response.data?.loginUser
                ?: return Result.failure(Exception("Empty login response"))

            Result.success(
                LoginResult(
                    user = User(
                        id = loginUser.userId,
                        email = email
                    ),
                    token = loginUser.token
                )
            )

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}