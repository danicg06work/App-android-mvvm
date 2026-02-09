package com.example.apptema3danielcazalilla.presentation.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.apptema3danielcazalilla.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    data class LoginResult(
        val success: Boolean,
        val errorMessage: String? = null
    )

    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            _loginResult.value = LoginResult(false, "Rellena todos los campos")
            return
        }

        val success = loginUseCase(username, password)
        _loginResult.value = if (success) {
            LoginResult(true)
        } else {
            LoginResult(false, "Usuario o contrasena incorrectos")
        }
    }
}
