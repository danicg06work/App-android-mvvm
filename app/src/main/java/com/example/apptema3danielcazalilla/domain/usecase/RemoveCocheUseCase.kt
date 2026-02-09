package com.example.apptema3danielcazalilla.domain.usecase

import com.example.apptema3danielcazalilla.domain.repository.CocheRepository
import javax.inject.Inject

class RemoveCocheUseCase @Inject constructor(
    private val repository: CocheRepository
) {
    operator fun invoke(id: Long): Boolean {
        return repository.removeCoche(id)
    }
}
