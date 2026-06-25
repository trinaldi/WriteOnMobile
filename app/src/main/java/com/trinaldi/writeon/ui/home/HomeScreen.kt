package com.trinaldi.writeon.ui.home

import android.text.Layout
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.trinaldi.writeon.data.local.TokenManager

@Composable
fun HomeScreen() {

  val context = LocalContext.current
  val tokenManager = remember { TokenManager(context) }

  val scope = rememberCoroutineScope()

  var email by remember { mutableStateOf("") }

  LaunchedEffect(Unit) {
    email = tokenManager.getEmail() ?: ""
  }


  Box(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
  ) {
    Text(text = "Hello, $email")
  }
}
