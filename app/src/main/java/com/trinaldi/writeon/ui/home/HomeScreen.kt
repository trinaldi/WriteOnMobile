package com.trinaldi.writeon.ui.home

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.trinaldi.writeon.ui.affirmation.AffirmationScreen
import com.trinaldi.writeon.ui.affirmation.AffirmationViewModel

@Composable
fun HomeScreen(
  viewModel: AffirmationViewModel
) {
  val state by viewModel.uiState.collectAsState()

  when {
    state.isLoading -> {
      Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
      ) {
        CircularProgressIndicator()
      }
    }

    state.error != null -> {
      Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
      ) {
        Text(state.error!!)
      }
    }

    state.affirmations.isNotEmpty() -> {
      AffirmationScreen(
        affirmations = state.affirmations
      )
    }
  }
}