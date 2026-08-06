package com.trinaldi.writeon.ui.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.*
import com.trinaldi.writeon.WriteOnApplication
import com.trinaldi.writeon.data.local.TokenManager
import com.trinaldi.writeon.data.repository.RemoteAffirmationRepository
import com.trinaldi.writeon.data.repository.RemoteAuthRepository
import com.trinaldi.writeon.data.repository.RemoteDayRepository
import com.trinaldi.writeon.ui.affirmation.AffirmationViewModel
import com.trinaldi.writeon.ui.common.UiEvent
import com.trinaldi.writeon.ui.day.DayViewModel
import com.trinaldi.writeon.ui.login.LoginScreen
import com.trinaldi.writeon.ui.login.LoginViewModel
import com.trinaldi.writeon.ui.main.MainScreen
@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val context = LocalContext.current

    val app = context.applicationContext as WriteOnApplication
    val apiService = app.apiService

    val tokenManager = remember { TokenManager(context) }

    val loginViewModel = remember {
        LoginViewModel(
            RemoteAuthRepository(apiService),
            tokenManager
        )
    }

    val loginUiState by loginViewModel.uiState.collectAsState()

    var startDestination by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        val token = tokenManager.getToken()

        startDestination = if (!token.isNullOrEmpty()) {
            "home"
        } else {
            "login"
        }
    }

    if (startDestination == null) return

    NavHost(
        navController = navController,
        startDestination = startDestination!!
    ) {

        composable("login") {
            LoginScreen(
                uiState = loginUiState,
                onEmailChange = loginViewModel::onEmailChange,
                onPasswordChange = loginViewModel::onPasswordChange,
                onLoginClick = {
                    loginViewModel.login { result ->
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }
            )
        }

        composable("home") {
            val affirmationViewModel = remember {
                AffirmationViewModel(
                    RemoteAffirmationRepository(apiService),
                    tokenManager
                )
            }

            val dayViewModel = remember {
                DayViewModel(
                    RemoteDayRepository(apiService)
                )
            }

            LaunchedEffect(Unit) {
                affirmationViewModel.events.collect { event ->
                    when (event) {
                        UiEvent.Logout, UiEvent.NavigateToLogin -> {
                            navController.navigate("login") {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                }
            }

            MainScreen(
                affirmationViewModel = affirmationViewModel,
                dayViewModel = dayViewModel,
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}