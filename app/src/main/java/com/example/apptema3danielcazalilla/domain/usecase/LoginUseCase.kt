package com.example.apptema3danielcazalilla.domain.usecase

import com.example.apptema3danielcazalilla.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(username: String, password: String): Boolean {
        return repository.login(username, password)
    }
}
