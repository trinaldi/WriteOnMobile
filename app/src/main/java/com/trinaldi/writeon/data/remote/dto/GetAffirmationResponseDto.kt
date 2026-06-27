package com.trinaldi.writeon.data.remote.dto

data class GetAffirmationResponseDto(
    val data: Data?
) {
    data class Data(
        val affirmations: List<AffirmationDto>
    )
}