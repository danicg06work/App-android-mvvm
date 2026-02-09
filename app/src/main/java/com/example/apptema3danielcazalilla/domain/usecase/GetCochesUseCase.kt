package com.example.apptema3danielcazalilla.domain.usecase

import androidx.lifecycle.LiveData
import com.example.apptema3danielcazalilla.domain.model.Coche
import com.example.apptema3danielcazalilla.domain.repository.CocheRepository
import javax.inject.Inject

class GetCochesUseCase @Inject constructor(
    private val repository: CocheRepository
) {
    operator fun invoke(): LiveData<List<Coche>> = repository.observeCoches()
}
