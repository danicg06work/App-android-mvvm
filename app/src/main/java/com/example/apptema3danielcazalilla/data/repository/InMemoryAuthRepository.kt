package com.example.apptema3danielcazalilla.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.apptema3danielcazalilla.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryAuthRepository @Inject constructor() : AuthRepository {

    private val loggedUser = MutableLiveData<String?>(null)
    private val users = mapOf(
        "admin" to "admin",
        "santi" to "1234"
    )

    override fun login(username: String, password: String): Boolean {
        val valid = users[username] == password
        if (valid) {
            loggedUser.value = username
        }
        return valid
    }

    override fun logout() {
        loggedUser.value = null
    }

    override fun observeLoggedUser(): LiveData<String?> = loggedUser
}
