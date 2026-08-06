package com.trinaldi.writeon.data.remote

import com.trinaldi.writeon.data.remote.dto.AddAffirmationRequestDto
import com.trinaldi.writeon.data.remote.dto.AddAffirmationResponseDto
import com.trinaldi.writeon.data.remote.dto.AffirmationDto
import com.trinaldi.writeon.data.remote.dto.GetAffirmationDataDto
import com.trinaldi.writeon.data.remote.dto.GetAffirmationRequestDto
import com.trinaldi.writeon.data.remote.dto.GetAffirmationResponseDto
import com.trinaldi.writeon.data.remote.dto.GetDaysDataDto
import com.trinaldi.writeon.data.remote.dto.GetDaysRequestDto
import com.trinaldi.writeon.data.remote.dto.GraphQLResponseDto
import com.trinaldi.writeon.data.remote.dto.LoginRequestDto
import com.trinaldi.writeon.data.remote.dto.LoginResponseDto
import com.trinaldi.writeon.data.remote.dto.ToggleAffirmationRequestDto
import com.trinaldi.writeon.data.remote.dto.ToggleAffirmationResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST(".")
    suspend fun login(
        @Body request: LoginRequestDto
    ): LoginResponseDto

    @POST(".")
    suspend fun getAffirmations(
        @Body request: GetAffirmationRequestDto
    ): GraphQLResponseDto<GetAffirmationDataDto>

    @POST(".")
    suspend fun addAffirmation(
        @Body request: AddAffirmationRequestDto
    ): AddAffirmationResponseDto

    @POST(".")
    suspend fun toggleAffirmation(
        @Body request: ToggleAffirmationRequestDto
    ): ToggleAffirmationResponseDto

    @POST(".")
    suspend fun getDays(
        @Body request: GetDaysRequestDto
    ): GraphQLResponseDto<GetDaysDataDto>
}
