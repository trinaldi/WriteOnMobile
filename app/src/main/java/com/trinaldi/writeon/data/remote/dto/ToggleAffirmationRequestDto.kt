package com.trinaldi.writeon.data.remote.dto

data class ToggleAffirmationRequestDto(
    val query: String,
    val variables: Variables
) {
    data class Variables(
        val affirmationId: String
    )
}
