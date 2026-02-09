package com.example.apptema3danielcazalilla.presentation.coches

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.apptema3danielcazalilla.domain.model.Coche
import com.example.apptema3danielcazalilla.domain.usecase.GetCochesUseCase
import com.example.apptema3danielcazalilla.domain.usecase.RemoveCocheUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CochesViewModel @Inject constructor(
    getCochesUseCase: GetCochesUseCase,
    private val removeCocheUseCase: RemoveCocheUseCase
) : ViewModel() {

    val coches: LiveData<List<Coche>> = getCochesUseCase()

    fun removeCoche(id: Long) {
        removeCocheUseCase(id)
    }
}
