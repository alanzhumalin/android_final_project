package com.example.acoustics.presentation.request.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acoustics.domain.usecase.city.GetCitiesUseCase
import com.example.acoustics.domain.usecase.product.GetProductByIdUseCase
import com.example.acoustics.domain.usecase.request.CreateRequestItem
import com.example.acoustics.domain.usecase.request.CreateRequestUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import javax.inject.Inject

@HiltViewModel
class CreateRequestViewModel @Inject constructor(
    private val getCities: GetCitiesUseCase,
    private val getProductById: GetProductByIdUseCase,
    private val createRequest: CreateRequestUseCase
) : ViewModel() {

    var state = mutableStateOf(CreateRequestState())
        private set

    fun load(productIds: List<Long>) {
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true, error = null)

            try {
                val cities = getCities()
                val products = productIds.map { getProductById(it) }
                val counts = products.associate { it.id to (state.value.counts[it.id] ?: 1) }

                state.value = state.value.copy(
                    isLoading = false,
                    cities = cities,
                    selectedCity = state.value.selectedCity ?: cities.firstOrNull(),
                    products = products,
                    counts = counts
                )
            } catch (e: Exception) {
                state.value = state.value.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun onAddressChange(v: String) {
        state.value = state.value.copy(address = v)
    }

    fun onCommentsChange(v: String) {
        state.value = state.value.copy(comments = v)
    }

    fun onCitySelected(cityId: Long) {
        val city = state.value.cities.firstOrNull { it.id == cityId }
        state.value = state.value.copy(selectedCity = city)
    }

    fun inc(productId: Long) {
        val current = state.value.counts[productId] ?: 1
        state.value = state.value.copy(counts = state.value.counts + (productId to (current + 1)))
    }

    fun dec(productId: Long) {
        val current = state.value.counts[productId] ?: 1
        val next = (current - 1).coerceAtLeast(1)
        state.value = state.value.copy(counts = state.value.counts + (productId to next))
    }

    fun submit() {
        val s = state.value
        val cityId = s.selectedCity?.id ?: return
        if (s.address.isBlank()) {
            state.value = s.copy(error = "Введите адрес")
            return
        }

        viewModelScope.launch {
            state.value = s.copy(isLoading = true, error = null)
            try {
                val items = s.products.map { p ->
                    CreateRequestItem(
                        productId = p.id,
                        count = s.counts[p.id] ?: 1,
                        price = p.price.toLong()
                    )
                }

                createRequest(
                    address = s.address.trim(),
                    cityId = cityId,
                    comments = s.comments.trim(),
                    items = items
                )

                state.value = state.value.copy(isLoading = false, success = true)
            } catch (e: Exception) {
                state.value = state.value.copy(isLoading = false, error = e.message)
            }
        }
    }
}
