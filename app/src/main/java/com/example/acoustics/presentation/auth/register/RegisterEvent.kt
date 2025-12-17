package com.example.acoustics.presentation.auth.register


sealed class RegisterEvent {
    data class OnNameChange(val value: String) : RegisterEvent()
    data class OnSurnameChange(val value: String) : RegisterEvent()
    data class OnPhoneChange(val value: String) : RegisterEvent()
    data class OnPasswordChange(val value: String) : RegisterEvent()
    data class OnCitySelected(val cityId: Long) : RegisterEvent()
    object OnRegisterClick : RegisterEvent()
}
