package com.trinaldi.writeon.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import com.trinaldi.writeon.ui.affirmation.AddAffirmationForm
import com.trinaldi.writeon.ui.affirmation.AffirmationScreen
import com.trinaldi.writeon.ui.affirmation.AffirmationViewModel
import com.trinaldi.writeon.ui.common.UiEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  viewModel: AffirmationViewModel,
  navController: NavController,

) {
  val sheetState = rememberModalBottomSheetState(
    skipPartiallyExpanded = true
  )

  val showSheet by viewModel.showAddSheet.collectAsState()
  val state by viewModel.uiState.collectAsState()

  if (showSheet) {
    ModalBottomSheet(
      onDismissRequest = { viewModel.closeAddSheet() },
      sheetState = sheetState
    ) {
      AddAffirmationForm(
        onSubmit = { body, author ->
          viewModel.addAffirmation(body, author)
          viewModel.closeAddSheet()
        }
      )
    }
  }
  Scaffold(
    floatingActionButton = {
      FloatingActionButton(
        onClick = { viewModel.openAddSheet() }
      ) {
        Text("+")
      }
    }
  ) { padding ->
    Box(modifier = Modifier.padding(padding)) {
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

        state.affirmations.isEmpty() -> {
          Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = "No affirmations yet.\nTap + to create your first one.",
              style = MaterialTheme.typography.bodyLarge,
              textAlign = TextAlign.Center
            )
          }
        }
        else -> {
          AffirmationScreen(
            affirmations = state.affirmations,
            onHide = { affirmation ->
              viewModel.toggleAffirmation(affirmation.id)
            }
          )
        }
      }
    }
  }
}