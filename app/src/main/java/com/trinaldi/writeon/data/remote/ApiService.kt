package com.trinaldi.writeon.data.remote

import com.trinaldi.writeon.data.remote.dto.LoginRequestDto
import com.trinaldi.writeon.data.remote.dto.LoginResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST(".")
    suspend fun login(
        @Body request: LoginRequestDto
    ): LoginResponseDto
}
