package com.trinaldi.writeon.domain.model

data class Affirmation(
    val id: String,
    val body: String,
    val author: String?,
    val show: Boolean
)

