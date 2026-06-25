package com.trinaldi.writeon.ui.navigation

import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.compose.*
import com.trinaldi.writeon.data.repository.FakeAuthRepository
import com.trinaldi.writeon.ui.home.HomeScreen
import com.trinaldi.writeon.ui.login.LoginScreen
import com.trinaldi.writeon.ui.login.LoginViewModel

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    val viewModel = remember {
        LoginViewModel(FakeAuthRepository())
    }

    val uiState by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                uiState = uiState,
                onEmailChange = viewModel::onEmailChange,
                onPasswordChange = viewModel::onPasswordChange,
                onLoginClick = {
                    viewModel.login { email ->
                        navController.navigate("home/$email")
                    }
                }
            )
        }

        composable("home/{email}") { backStack ->
            val email = backStack.arguments?.getString("email") ?: ""
            HomeScreen(email)
        }
    }
}
