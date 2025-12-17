package com.example.acoustics.presentation.product.search

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acoustics.domain.usecase.product.SearchProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchProducts: SearchProductsUseCase
) : ViewModel() {

    var state = mutableStateOf(SearchState())
        private set
    private var searchJob: Job? = null
    fun onQueryChange(value: String) {
        state.value = state.value.copy(query = value, error = null)

        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            delay(400)

            val query = value.trim()
            if (query.isBlank()) {
                state.value = state.value.copy(products = emptyList())
                return@launch
            }

            state.value = state.value.copy(isLoading = true)

            try {
                val result = searchProducts(name = query)
                state.value = state.value.copy(
                    isLoading = false,
                    products = result
                )
            } catch (e: Exception) {
                state.value = state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Search failed"
                )
            }
        }

    }

    fun search() {
        val q = state.value.query.trim()
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true, error = null)

            try {
                val result = if (q.isBlank()) emptyList() else searchProducts(name = q)
                state.value = state.value.copy(
                    isLoading = false,
                    products = result
                )
            } catch (e: Exception) {
                state.value = state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }
}
