package com.example.apptema3danielcazalilla.domain.usecase

import androidx.lifecycle.LiveData
import com.example.apptema3danielcazalilla.domain.repository.AuthRepository
import javax.inject.Inject

class ObserveLoggedUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(): LiveData<String?> = repository.observeLoggedUser()
}
