package com.trinaldi.writeon.data.remote.dto

data class AddAffirmationResponseDto(
    val data: Data?
) {
    data class Data(
        val addAffirmation: AddAffirmationPayload
    )

    data class AddAffirmationPayload(
        val errors: List<String>?,
        val affirmation: AffirmationDto?
    )
}