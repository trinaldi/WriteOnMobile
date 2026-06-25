package com.trinaldi.writeon.data.repository

import com.trinaldi.writeon.domain.model.LoginResult
import com.trinaldi.writeon.domain.model.User
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class FakeAuthRepository : AuthRepository {

  override suspend fun login(
    email: String,
    password: String
  ): Result<LoginResult> {
    return Result.success(
      LoginResult(
        user = User(
          id = "1",
          email = email
        ),
        token = "fake-token"
      )
    )
  }
}
