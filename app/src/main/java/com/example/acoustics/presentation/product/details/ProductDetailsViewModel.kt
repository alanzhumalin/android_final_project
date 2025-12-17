package com.example.acoustics.presentation.product.details

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acoustics.domain.usecase.local.AddToFavoritesUseCase
import com.example.acoustics.domain.usecase.local.IsFavoriteUseCase
import com.example.acoustics.domain.usecase.local.RemoveFromFavoritesUseCase
import com.example.acoustics.domain.usecase.product.GetProductByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailsViewModel @Inject constructor(
    private val getProductById: GetProductByIdUseCase,
    private val addToFavorites: AddToFavoritesUseCase,
    private val removeFromFavorites: RemoveFromFavoritesUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase
) : ViewModel() {

    var state = mutableStateOf(ProductDetailsState())
        private set

    fun load(productId: Long) {
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true)

            try {

                val product = getProductById(productId)
                val isFav = isFavoriteUseCase(productId)

                state.value = state.value.copy(
                    isLoading = false,
                    product = product,
                    isFavorite = isFav,
                    error = null
                )
            } catch (e: Exception) {
                state.value = state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val productId = state.value.product?.id ?: return@launch
            if (state.value.isFavorite) {
                removeFromFavorites(productId)
            } else {
                addToFavorites(productId)
            }
            state.value = state.value.copy(
                isFavorite = !state.value.isFavorite
            )
        }
    }
}
