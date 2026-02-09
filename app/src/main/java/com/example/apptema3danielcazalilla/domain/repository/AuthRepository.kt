package com.example.apptema3danielcazalilla.domain.repository

import androidx.lifecycle.LiveData

interface AuthRepository {
    fun login(username: String, password: String): Boolean
    fun logout()
    fun observeLoggedUser(): LiveData<String?>
}
