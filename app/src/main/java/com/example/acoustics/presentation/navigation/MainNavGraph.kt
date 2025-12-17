package com.example.acoustics.presentation.navigation
import com.example.acoustics.presentation.product.search.ProductSearchScreen

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.acoustics.presentation.favorites.FavoritesScreen
import com.example.acoustics.presentation.product.details.ProductDetailsScreen
import com.example.acoustics.presentation.product.image_view.ImageViewerScreen
import com.example.acoustics.presentation.product.list.ProductListScreen
import com.example.acoustics.presentation.product.list.ProductListViewModel
import com.example.acoustics.presentation.profile.ProfileScreen
import com.example.acoustics.presentation.profile.ProfileViewModel
import com.example.acoustics.presentation.request.create.CreateRequestScreen
import com.example.acoustics.presentation.request.my_requests.RequestsScreen

@Composable
fun MainNavGraph(
    navController: NavHostController,
    rootNavController: NavHostController,
    padding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = Route.Products.route,
        modifier = Modifier.padding(padding)
    ) {

        composable(Route.Products.route) {
            val vm: ProductListViewModel = hiltViewModel()

            ProductListScreen(
                state = vm.state.value,
                onProductClick = { productId ->
                    navController.navigate(Route.ProductDetails.createRoute(productId))
                },
                onSearchClick = {
                    navController.navigate(Route.ProductSearch.route)
                }
            )

        }

        composable(Route.ImageViewer.route) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url").orEmpty()
            ImageViewerScreen (
                url = java.net.URLDecoder.decode(url, "UTF-8"),
                onBack = { navController.popBackStack() }
            )
        }

        composable(Route.ProductSearch.route) {
            ProductSearchScreen(
                onBack = { navController.popBackStack() },
                onProductClick = { productId ->
                    navController.navigate(Route.ProductDetails.createRoute(productId))
                }
            )
        }

        composable(Route.Favorites.route) {
            FavoritesScreen(
                onCreateRequestClick = { ids ->
                    navController.navigate(
                        Route.CreateRequest.createRoute(ids.joinToString(","))
                    )
                }
            )
        }

        composable(route = Route.CreateRequest.route) { backStackEntry ->
            val idsArg = backStackEntry.arguments?.getString("productIds").orEmpty()
            val ids = idsArg.split(",").filter { it.isNotBlank() }.map { it.toLong() }

            CreateRequestScreen(
                selectedProductIds = ids,
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }

        composable(
            route = Route.ProductDetails.route
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")!!

            ProductDetailsScreen(
                productId = productId,
                onBack = { navController.popBackStack() },
                onImageClick = { url ->
                    navController.navigate(Route.ImageViewer.createRoute(url))
                }
            )

        }

        composable(Route.Requests.route) {
            RequestsScreen()
        }

        composable(Route.Profile.route) {
            val vm: ProfileViewModel = hiltViewModel()

            ProfileScreen(
                state = vm.state.value,
                onLogout = {
                    vm.logout()
                    rootNavController.navigate(Route.Login.route) {
                        popUpTo(Route.Main.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
