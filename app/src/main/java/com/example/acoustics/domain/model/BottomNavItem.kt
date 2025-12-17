package com.example.acoustics.domain.model
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.acoustics.presentation.navigation.Route

data class BottomNavItem(
    val route: Route,
    val icon: ImageVector,
    val label: String
)
