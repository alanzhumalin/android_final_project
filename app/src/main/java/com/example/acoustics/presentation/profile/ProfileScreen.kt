package com.example.acoustics.presentation.profile
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.acoustics.presentation.profile.components.UserProfileCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    state: ProfileState,
    onLogout: () -> Unit
) {
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.Black

                ),
                title = {
                    Text(
                        text = "Profile",
                        fontWeight = FontWeight.Medium
                    )
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.isLoading -> CircularProgressIndicator(color = Color.Blue, modifier = Modifier.align(Alignment.Center))

                state.user != null -> {
                    UserProfileCard (
                        user = state.user,
                        onLogout = onLogout
                    )
                }

                state.error != null -> {
                    Text(
                        text = "Sign in",
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
