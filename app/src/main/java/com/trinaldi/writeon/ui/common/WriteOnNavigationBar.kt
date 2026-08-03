package com.trinaldi.writeon.ui.common

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.trinaldi.writeon.ui.theme.Nord1
import com.trinaldi.writeon.ui.theme.Nord2
import com.trinaldi.writeon.ui.theme.Nord4
import com.trinaldi.writeon.ui.theme.Nord8

@Composable
fun WriteOnNavigationBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    NavigationBar(
        containerColor = Nord1
    ) {
        NavigationBarItem(
            selected = selectedTab == 1,
            onClick = { onTabSelected(1) },
            icon = { Icon(Icons.Default.Book, contentDescription = "WriteOn") },
            label = { Text("WriteOn") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Nord8,
                selectedTextColor = Nord8,
                unselectedIconColor = Nord4,
                unselectedTextColor = Nord4,
                indicatorColor = Nord2
            )
        )
        NavigationBarItem(
            selected = selectedTab == 0,
            onClick = { onTabSelected(0) },
            icon = { Icon(Icons.Default.Star, contentDescription = "Affirmations") },
            label = { Text("Affirmations") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Nord8,
                selectedTextColor = Nord8,
                unselectedIconColor = Nord4,
                unselectedTextColor = Nord4,
                indicatorColor = Nord2
            )
        )
    }
}