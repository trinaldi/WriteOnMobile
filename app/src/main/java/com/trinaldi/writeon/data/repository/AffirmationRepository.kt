package com.trinaldi.writeon.data.repository

import com.trinaldi.writeon.data.remote.dto.GetAffirmationResponseDto
import com.trinaldi.writeon.domain.model.Affirmation

interface AffirmationRepository {

  suspend fun getAffirmations(show: Boolean = true): Result<List<Affirmation>>

  suspend fun addAffirmation(
    body: String,
    author: String,
    show: Boolean
  ): Result<Affirmation>

  suspend fun toggleAffirmation(
    affirmationId: String
  ): Result<Affirmation>
}
