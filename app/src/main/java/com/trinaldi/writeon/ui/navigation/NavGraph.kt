package com.trinaldi.writeon.ui.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.*
import com.trinaldi.writeon.data.local.TokenManager
import com.trinaldi.writeon.data.repository.RemoteAuthRepository
import com.trinaldi.writeon.ui.home.HomeScreen
import com.trinaldi.writeon.ui.login.LoginScreen
import com.trinaldi.writeon.ui.login.LoginViewModel

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val context = LocalContext.current

    val tokenManager = remember { TokenManager(context) }

    var startDestination by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        val token = tokenManager.getToken()

        startDestination = if (token.isNullOrEmpty()) {
            "login"
        } else {
            "home"
        }
    }

    if (startDestination == null) return

    val viewModel = remember {
        LoginViewModel(
            RemoteAuthRepository(),
            tokenManager
        )
    }

    val uiState by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = startDestination!!
    ) {

        composable("login") {
            LoginScreen(
                uiState = uiState,
                onEmailChange = viewModel::onEmailChange,
                onPasswordChange = viewModel::onPasswordChange,
                onLoginClick = {
                    viewModel.login { result ->
                        navController.navigate("home")
                    }
                }
            )
        }

        composable("home") {
            HomeScreen()
        }
    }
}