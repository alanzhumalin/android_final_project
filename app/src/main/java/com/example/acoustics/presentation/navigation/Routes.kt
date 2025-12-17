package com.example.acoustics.presentation.navigation

sealed class Route(val route: String) {
    object Login : Route("login")
    object Register : Route("register")
    object Main : Route("main")
    object Products : Route("products")
    object Favorites : Route("favorites")
    object Requests : Route("requests")
    object Profile : Route("profile")
    object ProductDetails : Route("product_details/{productId}") {
        fun createRoute(productId: String) = "product_details/$productId"
    }
    object CreateRequest : Route("create_request/{productIds}") {
        fun createRoute(productIds: String) =
            "create_request/$productIds"
    }
    object ProductSearch : Route("product_search")
    object ImageViewer : Route("image_viewer?url={url}") {
        fun createRoute(url: String) =
            "image_viewer?url=${java.net.URLEncoder.encode(url, "UTF-8")}"
    }

}
