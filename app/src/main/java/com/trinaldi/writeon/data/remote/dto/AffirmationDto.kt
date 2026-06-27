package com.trinaldi.writeon.data.remote.dto

data class AffirmationDto(
    val id: String,
    val body: String,
    val author: String?,
    val show: Boolean
)
