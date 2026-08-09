package com.trinaldi.writeon.ui.diary

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 48.dp, start = 20.dp, end = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (day != null) {
                val weekday = DateFormatter.weekday(day.date)
                val fullDate = DateFormatter.fullDate(day.date)

                Column(
                    modifier = Modifier
                        .border(
                            border = BorderStroke(1.dp, Nord6),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = weekday,
                        color = Nord8,
                        style = MaterialTheme.typography.titleSmall
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = fullDate,
                        color = Nord6,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            } else {
                Text(
                    text = "No entries yet",
                    color = Nord6,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}