package com.example.apptema3danielcazalilla.domain.usecase

import com.example.apptema3danielcazalilla.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke() {
        repository.logout()
    }
}
