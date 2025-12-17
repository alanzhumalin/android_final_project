package com.example.acoustics.presentation.auth.login


sealed class LoginEvent {
    data class OnPhoneChange(val value: String) : LoginEvent()
    data class OnPasswordChange(val value: String) : LoginEvent()
    object OnLoginClick : LoginEvent()
    object OnRegisterClick : LoginEvent()
}

