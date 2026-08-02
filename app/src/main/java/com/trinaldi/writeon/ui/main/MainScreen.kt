package com.trinaldi.writeon.ui.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import com.trinaldi.writeon.ui.affirmation.AffirmationViewModel
import com.trinaldi.writeon.ui.affirmation.AffirmationsScreen
import com.trinaldi.writeon.ui.common.WriteOnTopBar
import com.trinaldi.writeon.ui.diary.DiaryScreen

@Composable
fun MainScreen(
    affirmationViewModel: AffirmationViewModel,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(1) }

    Scaffold(
        topBar = { WriteOnTopBar() },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Book, contentDescription = "WriteOn") },
                    label = { Text("WriteOn") }
                )
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Star, contentDescription = "Affirmations") },
                    label = { Text("Affirmations") }
                )
            }
        },
        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(
                    onClick = { affirmationViewModel.openAddSheet() }
                ) {
                    Text("+")
                }
            }
        }
    ) { innerPadding ->
        when (selectedTab) {
            1 -> DiaryScreen(
                modifier = Modifier.padding(innerPadding)
            )
            0 -> AffirmationsScreen(
                viewModel = affirmationViewModel,
                modifier = Modifier.padding(innerPadding),
                onLogout = onLogout
            )
        }
    }
}