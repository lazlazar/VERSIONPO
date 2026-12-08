package com.example.xstich.ui.auth

import androidx.compose.runtime.*
import com.example.xstich.auth.AuthRepository

@Composable
fun AuthScreen(
    onAuthSuccess: () -> Unit
) {
    val authRepository = remember { AuthRepository() }
    var showRegister by remember { mutableStateOf(false) }
    if (showRegister) {
        RegisterScreen(
            onRegister = { email, password, onResult ->
                authRepository.register(email, password) { success, error ->
                    if (success) {
                        onAuthSuccess()
                    }
                    onResult(success, error)
                }
            },
            onOpenLogin = {
                showRegister = false
            }
        )
    } else {
        LoginScreen(
            onLogin = { email, password, onResult ->
                authRepository.login(email, password) { success, error ->
                    if (success) {
                        onAuthSuccess()
                    }
                    onResult(success, error)
                }
            },
            onOpenRegister = {
                showRegister = true
            }
        )
    }
}