package com.example.acoustics.presentation.auth.register

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.acoustics.domain.usecase.auth.RegisterUseCase
import com.example.acoustics.domain.usecase.city.GetCitiesUseCase

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val getCitiesUseCase: GetCitiesUseCase
) : ViewModel() {

    var state = mutableStateOf(RegisterState())
        private set
    init {
        loadCities()
    }
    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.OnNameChange ->
                state.value = state.value.copy(name = event.value)

            is RegisterEvent.OnSurnameChange ->
                state.value = state.value.copy(surname = event.value)

            is RegisterEvent.OnPhoneChange ->
                state.value = state.value.copy(phone = event.value)

            is RegisterEvent.OnPasswordChange ->
                state.value = state.value.copy(password = event.value)
            is RegisterEvent.OnCitySelected -> {
                val city = state.value.cities.firstOrNull { it.id == event.cityId }
                state.value = state.value.copy(selectedCity = city)
            }
            RegisterEvent.OnRegisterClick -> register()
        }
    }
    private fun loadCities() {
        viewModelScope.launch {
            try {
                val cities = getCitiesUseCase()
                state.value = state.value.copy(
                    cities = cities,
                    selectedCity = state.value.selectedCity ?: cities.firstOrNull()
                )
            } catch (e: Exception) {
                state.value = state.value.copy(error = e.message)
            }
        }
    }
    private fun register() {
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true, error = null)

            try {
                val cityId = state.value.selectedCity?.id
                    ?: throw IllegalStateException("Select a city")

                registerUseCase(
                    name = state.value.name,
                    surname = state.value.surname,
                    phone = state.value.phone,
                    password = state.value.password,
                    cityId = cityId.toInt()
                )
                state.value = state.value.copy(
                    isLoading = false,
                    isSuccess = true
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
