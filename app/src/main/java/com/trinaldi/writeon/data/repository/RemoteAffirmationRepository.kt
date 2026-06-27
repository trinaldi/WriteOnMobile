package com.trinaldi.writeon.data.repository

import android.R.attr.data
import com.trinaldi.writeon.data.remote.dto.GetAffirmationRequestDto
import com.trinaldi.writeon.domain.model.Affirmation
import com.trinaldi.writeon.data.remote.ApiService
import com.trinaldi.writeon.data.remote.dto.AddAffirmationRequestDto
import com.trinaldi.writeon.data.remote.dto.AddAffirmationResponseDto
import com.trinaldi.writeon.data.remote.dto.ToggleAffirmationRequestDto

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
        author: String?,
        show: Boolean
    ): Result<Affirmation> {
        return try {
            val query = """
                mutation AddAffirmation(${'$'}body: String, ${'$'}author: String, ${'$'}show: Boolean) {
                  addAffirmation(input: {
                    body: ${'$'}body,
                    author: ${'$'}author,
                    show: ${'$'}show
                  }) {
                    errors
                    affirmation {
                      id
                      body
                      author
                      show
                    }
                  }
                }
            """.trimIndent()


            val response = apiService.addAffirmation(
                AddAffirmationRequestDto(
                    query = query,
                    variables = AddAffirmationRequestDto.Variables(
                        body = body,
                        author = author,
                        show = show
                    )
                )
            )

            val payload = response.data?.addAffirmation
                ?: return Result.failure(Exception("Empty response"))

            val affirmationDto = payload.affirmation
                ?: return Result.failure(Exception("No affirmation returned"))

            return Result.success(
                Affirmation(
                    id = affirmationDto.id,
                    body = affirmationDto.body,
                    author = affirmationDto.author,
                    show = affirmationDto.show
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun toggleAffirmation(affirmationId: String): Result<Affirmation> {
      return try {
          val query = """
                  mutation ToggleAffirmation(${'$'}affirmationId: String!){
                      toggleAffirmation(input: { affirmationId: ${'$'}affirmationId }) {
                        errors
                        affirmation {
                          id
                          body
                          show
                        }
                      }
                    }
          """.trimIndent()

          val response = apiService.toggleAffirmation(
              ToggleAffirmationRequestDto(
                  query = query,
                  variables = ToggleAffirmationRequestDto.Variables(
                      affirmationId = affirmationId,
                  )
              )
          )

          val payload = response.data?.toggleAffirmation
              ?: return Result.failure(Exception("Empty response"))

          val affirmationDto = payload.affirmation
              ?: return Result.failure(Exception("No affirmation returned"))

          return Result.success(
              Affirmation(
                  id = affirmationDto.id,
                  body = affirmationDto.body,
                  author = affirmationDto.author,
                  show = affirmationDto.show
              )
          )
      } catch (e: Exception) {
          Result.failure(e)
      }
    }
}