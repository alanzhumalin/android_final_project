package com.example.acoustics.presentation.profile

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acoustics.domain.usecase.auth.LogoutUseCase
import com.example.acoustics.domain.usecase.profile.GetProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getProfile: GetProfileUseCase,
    private val logoutUseCase: LogoutUseCase

) : ViewModel() {

    var state = mutableStateOf(ProfileState())
        private set

    init {
        load()
    }

    private fun load() {
        viewModelScope.launch {
            state.value = state.value.copy(isLoading = true)
            try {
                val user = getProfile()
                state.value = state.value.copy(
                    isLoading = false,
                    user = user
                )
            } catch (e: Exception) {
                state.value = state.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
        }
    }

}
