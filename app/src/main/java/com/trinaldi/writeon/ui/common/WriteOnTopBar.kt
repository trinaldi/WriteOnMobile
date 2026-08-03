package com.trinaldi.writeon.ui.common

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.trinaldi.writeon.ui.theme.Nord1
import com.trinaldi.writeon.ui.theme.Nord8

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WriteOnTopBar() {
    TopAppBar(
        title = {
            Text(
                text = "WriteOn",
                fontWeight = FontWeight.SemiBold,
                color = Nord8
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Nord1
        )
    )
}