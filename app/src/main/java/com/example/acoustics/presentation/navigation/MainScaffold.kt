package com.example.acoustics.presentation.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.acoustics.domain.model.BottomNavItem

@Composable
fun MainScaffold(
    navController: NavHostController,
    rootNavController: NavHostController
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val bottomRoutes = setOf(
        Route.Products.route,
        Route.Favorites.route,
        Route.Requests.route,
        Route.Profile.route
    )
    val bottomNavItems = listOf(
        BottomNavItem(Route.Products, Icons.Outlined.Storefront, "Products"),
        BottomNavItem(Route.Favorites, Icons.Rounded.Favorite, "Favorites"),
        BottomNavItem(Route.Requests, Icons.Filled.Receipt, "Requests"),
        BottomNavItem(Route.Profile, Icons.Default.Person, "Profile")
    )

    val showBottomBar = currentRoute in bottomRoutes

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar( containerColor = Color(0xFFFCFCFC)) {

                    bottomNavItems.forEach { item ->
                        val selected = currentRoute == item.route.route

                        val scale by androidx.compose.animation.core.animateFloatAsState(
                            targetValue = if (selected) 1.12f else 1f,
                            animationSpec = androidx.compose.animation.core.spring(
                                dampingRatio = 0.7f,
                                stiffness = 550f
                            ),
                            label = "navIconScale"
                        )

                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route.route) {
                                    launchSingleTop = true
                                    restoreState = true
                                    popUpTo(Route.Products.route) { saveState = true }
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label,
                                    modifier = Modifier.graphicsLayer {
                                        scaleX = scale
                                        scaleY = scale
                                    }
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    color = if (selected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.Blue,
                                unselectedIconColor = Color.Gray,
                                selectedTextColor = Color.Blue,
                                unselectedTextColor = Color.Gray,
                                indicatorColor = Color.Blue.copy(alpha = 0.15f)
                            )

                        )
                    }
                }

            }
        }
    ) { padding ->
        MainNavGraph(
            navController = navController,
            rootNavController = rootNavController,
            padding = padding
        )
    }
}
