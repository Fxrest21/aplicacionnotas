package com.example.notasapp.ui.screens.login
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
class LoginViewModel : ViewModel() {
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var showPassword by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set
    fun onEmailChange(newEmail: String) {
        email = newEmail
        error = null
    }
    fun onPasswordChange(newPassword: String) {
        password = newPassword
        error = null
    }
    fun onToggleShowPassword() {
        showPassword = !showPassword
    }

    fun onLogin(onLoginSuccess: (String) -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            error = "Completa todos los campos"
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            error = "Correo inválido"
            return
        }
        val username = email.substringBefore("@")
        onLoginSuccess(username)
    }
}
