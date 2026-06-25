package com.trinaldi.writeon.data.repository

import com.trinaldi.writeon.domain.model.User

interface AuthRepository {
    suspend fun login(
        email: String,
        password: String
    ): Result<User>
}
