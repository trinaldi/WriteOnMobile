package com.trinaldi.writeon.ui.affirmation

import com.trinaldi.writeon.domain.model.Affirmation

data class AffirmationUiState(
    val affirmations: List<Affirmation> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

