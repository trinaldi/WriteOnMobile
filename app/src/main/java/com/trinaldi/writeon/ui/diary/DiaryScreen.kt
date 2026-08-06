package com.trinaldi.writeon.ui.diary

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.trinaldi.writeon.ui.common.DateFormatter
import com.trinaldi.writeon.ui.day.DayViewModel
import com.trinaldi.writeon.ui.theme.Nord6
import com.trinaldi.writeon.ui.theme.Nord8

@Composable
fun DiaryScreen(
    viewModel: DayViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val day = state.days.firstOrNull()
    val weekday = day?.let {
        DateFormatter.weekday(it.date)
    }

    val fullDate = day?.let {
        DateFormatter.fullDate(it.date)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = weekday ?: "",
            color = Nord8,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = fullDate ?: "",
            color = Nord6,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}