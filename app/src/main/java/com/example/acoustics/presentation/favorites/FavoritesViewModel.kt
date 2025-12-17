package com.example.acoustics.presentation.favorites


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acoustics.domain.usecase.local.GetFavoritesUseCase
import com.example.acoustics.domain.usecase.local.RemoveFromFavoritesUseCase
import com.example.acoustics.domain.usecase.product.GetProductByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavorites: GetFavoritesUseCase,
    private val getProductById: GetProductByIdUseCase,
    private val removeFromFavorites: RemoveFromFavoritesUseCase
) : ViewModel() {

    var state = androidx.compose.runtime.mutableStateOf(FavoritesState())
        private set

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true)
            try {
                val ids = getFavorites()
                val products = ids.map { getProductById(it) }
                state.value = state.value.copy(
                    isLoading = false,
                    products = products
                )
            } catch (e: Exception) {
                state.value = state.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }


    fun removeFavorite(productId: Long) {
        viewModelScope.launch {
            removeFromFavorites(productId)

            state.value = state.value.copy(
                products = state.value.products.filterNot { it.id == productId }
            )
            loadFavorites()
        }
    }

}
