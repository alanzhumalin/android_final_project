package com.example.acoustics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import com.example.acoustics.domain.usecase.local.IsLoggedInUseCase
import com.example.acoustics.presentation.navigation.RootNavGraph
import com.example.acoustics.presentation.navigation.Route
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var isLoggedInUseCase: IsLoggedInUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            var startDestination by remember { mutableStateOf<String?>(null) }

            LaunchedEffect(Unit) {
                startDestination =
                    if (isLoggedInUseCase()) {
                        Route.Main.route
                    } else {
                        Route.Login.route
                    }
            }

            startDestination?.let {
                RootNavGraph(
                    navController = navController,
                    startDestination = it
                )
            }
        }
    }
}
