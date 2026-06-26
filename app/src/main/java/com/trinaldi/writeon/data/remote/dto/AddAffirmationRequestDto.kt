package com.trinaldi.writeon.data.remote.dto

data class AddAffirmationRequestDto(
    val query: String,
    val variables: Variables
) {
    data class Variables(
        val body: String,
        val author: String?,
        val show: Boolean = true
    )
}
