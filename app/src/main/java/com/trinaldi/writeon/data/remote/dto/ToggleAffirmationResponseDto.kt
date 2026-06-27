package com.trinaldi.writeon.data.remote.dto

data class ToggleAffirmationResponseDto(
    val data: Data?
) {
    data class Data(
        val toggleAffirmation: ToggleAffirmationPayload
    )

    data class ToggleAffirmationPayload(
        val errors: List<String>?,
        val affirmation: AffirmationDto?
    )
}
