package com.trinaldi.writeon.data.repository

import com.trinaldi.writeon.data.remote.dto.GetAffirmationRequestDto
import com.trinaldi.writeon.domain.model.Affirmation
import com.trinaldi.writeon.data.remote.ApiService

class RemoteAffirmationRepository(
    private val apiService: ApiService
) : AffirmationRepository {

    override suspend fun getAffirmations(show: Boolean): Result<List<Affirmation>> {
        return try {
            val query = $$"""
                query GetAffirmations($show: Boolean) {
                  affirmations(show: $show) {
                    id
                    body
                    author
                    show
                  }
                }
            """.trimIndent()

            val response = apiService.getAffirmations(
                GetAffirmationRequestDto(
                    query = query,
                    variables = GetAffirmationRequestDto.Variables(show = show)
                )
            )

            val data = response.data
                ?: return Result.failure(Exception("Empty response"))

            val affirmations = data.affirmations.map {
                Affirmation(
                    id = it.id,
                    body = it.body,
                    author = it.author,
                    show = it.show
                )
            }
            Result.success(affirmations)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addAffirmation(
        body: String,
        author: String,
        show: Boolean
    ): Result<Affirmation> {
        TODO("Not yet implemented")
    }

    override suspend fun toggleAffirmation(affirmationId: String): Result<Affirmation> {
        TODO("Not yet implemented")
    }
}