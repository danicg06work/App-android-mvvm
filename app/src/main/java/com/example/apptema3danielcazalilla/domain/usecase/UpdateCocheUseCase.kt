package com.example.apptema3danielcazalilla.domain.usecase

import com.example.apptema3danielcazalilla.domain.model.Coche
import com.example.apptema3danielcazalilla.domain.repository.CocheRepository
import javax.inject.Inject

class UpdateCocheUseCase @Inject constructor(
    private val repository: CocheRepository
) {
    operator fun invoke(coche: Coche): Boolean {
        return repository.updateCoche(coche)
    }
}
