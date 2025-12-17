package com.example.acoustics.presentation.request.my_requests
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acoustics.domain.usecase.request.GetMyRequestsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import javax.inject.Inject

@HiltViewModel
class RequestsViewModel @Inject constructor(
    private val getMyRequests: GetMyRequestsUseCase
) : ViewModel() {

    var state = mutableStateOf(RequestsState())
        private set

    fun load() {
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true, error = null)
            try {
                val data = getMyRequests()
                state.value = state.value.copy(isLoading = false, requests = data)
            } catch (e: Exception) {
                state.value = state.value.copy(isLoading = false, error = e.message)
            }
        }
    }
}
