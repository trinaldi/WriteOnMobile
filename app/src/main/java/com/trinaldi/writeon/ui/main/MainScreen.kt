package com.trinaldi.writeon.ui.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.trinaldi.writeon.ui.affirmation.AffirmationViewModel
import com.trinaldi.writeon.ui.affirmation.AffirmationsScreen
import com.trinaldi.writeon.ui.common.WriteOnNavigationBar
import com.trinaldi.writeon.ui.common.WriteOnTopBar
import com.trinaldi.writeon.ui.day.DayViewModel
import com.trinaldi.writeon.ui.diary.DiaryScreen

@Composable
fun MainScreen(
    affirmationViewModel: AffirmationViewModel,
    dayViewModel: DayViewModel,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(1) }

    Scaffold(
        topBar = { WriteOnTopBar() },
        bottomBar = {
            WriteOnNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        when (selectedTab) {
            1 -> DiaryScreen(viewModel = dayViewModel, modifier = Modifier.padding(innerPadding))
            0 -> AffirmationsScreen(
                viewModel = affirmationViewModel,
                modifier = Modifier.padding(innerPadding),
                onLogout = onLogout
            )
        }
    }
}