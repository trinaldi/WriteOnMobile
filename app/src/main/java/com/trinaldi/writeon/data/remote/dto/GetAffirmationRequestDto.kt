package com.trinaldi.writeon.data.remote.dto

data class GetAffirmationRequestDto(
    val query: String,
    val variables: Variables
) {
    data class Variables(
        val show: Boolean
    )
}

