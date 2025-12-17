package com.example.acoustics.presentation.auth.login


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acoustics.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    var state = androidx.compose.runtime.mutableStateOf(LoginState())
        private set

    fun onEvent(event: LoginEvent) {
        when (event) {

            is LoginEvent.OnPhoneChange -> {
                state.value = state.value.copy(phone = event.value)
            }

            is LoginEvent.OnPasswordChange -> {
                state.value = state.value.copy(password = event.value)
            }

            LoginEvent.OnLoginClick -> {
                login()
            }

            LoginEvent.OnRegisterClick -> {

            }
        }
    }
    private fun login() {
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true, error = null)
            try {
                loginUseCase(
                    phone = state.value.phone,
                    password = state.value.password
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
