package com.trinaldi.writeon.data.repository

import com.trinaldi.writeon.data.remote.ApiService
import com.trinaldi.writeon.data.remote.dto.GetDaysRequestDto
import com.trinaldi.writeon.domain.model.ApiError
import com.trinaldi.writeon.domain.model.ApiException
import com.trinaldi.writeon.domain.model.Day

class RemoteDayRepository(
    private val apiService: ApiService
) : DayRepository {

    override suspend fun getDays(): Result<List<Day>> {
        return try {
            val query = """
                query GetDays {
                  days {
                    id
                    date
                  }
                }
            """.trimIndent()

            val response = apiService.getDays(
                GetDaysRequestDto(query)
            )

            response.errors?.firstOrNull()?.let { error ->
                return when (error.message) {
                    "Not authenticated" ->
                        Result.failure(ApiException(ApiError.Unauthorized))

                    else ->
                        Result.failure(
                            ApiException(ApiError.Generic(error.message))
                        )
                }
            }

            val data = response.data
                ?: return Result.failure(
                    ApiException(ApiError.Generic("Empty response"))
                )

            val days = data.days.map {
                Day(
                    id = it.id,
                    date = it.date
                )
            }

            Result.success(days)

        } catch (e: Exception) {
            Result.failure(
                ApiException(ApiError.Generic(e.message ?: "Unknown error"))
            )
        }
    }
}