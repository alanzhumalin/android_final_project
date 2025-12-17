package com.example.acoustics.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.acoustics.presentation.auth.login.LoginScreen
import com.example.acoustics.presentation.auth.login.LoginViewModel
import com.example.acoustics.presentation.auth.register.RegisterScreen
import com.example.acoustics.presentation.auth.register.RegisterViewModel
import com.example.acoustics.presentation.request.create.CreateRequestScreen

@Composable
fun RootNavGraph(
    navController: NavHostController,
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(Route.CreateRequest.route) { backStackEntry ->
            val idsArg = backStackEntry.arguments?.getString("productIds").orEmpty()
            val ids = idsArg.split(",").filter { it.isNotBlank() }.map { it.toLong() }

            CreateRequestScreen(
                selectedProductIds = ids,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }

        composable(Route.Login.route) {
            val vm: LoginViewModel = hiltViewModel()

            LaunchedEffect (vm.state.value.isSuccess) {
                if (vm.state.value.isSuccess) {
                    navController.navigate(Route.Main.route) {
                        popUpTo(Route.Login.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }

            LoginScreen(
                state = vm.state.value,
                onEvent = vm::onEvent,
                onRegisterClick = {
                    navController.navigate(Route.Register.route)
                }
            )
        }

        composable(Route.Register.route) {
            val vm: RegisterViewModel = hiltViewModel()
            RegisterScreen(
                state = vm.state.value,
                onEvent = vm::onEvent,
                navController = navController
            )
        }

        composable(Route.Main.route) {
            val mainNavController = rememberNavController()
            MainScaffold(
                navController = mainNavController,
                rootNavController = navController,
            )
        }

    }
}
