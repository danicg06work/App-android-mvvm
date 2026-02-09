package com.example.apptema3danielcazalilla.presentation.add

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.apptema3danielcazalilla.domain.model.Coche
import com.example.apptema3danielcazalilla.domain.usecase.AddCocheUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AddCocheViewModel @Inject constructor(
    private val addCocheUseCase: AddCocheUseCase
) : ViewModel() {

    data class AddResult(
        val success: Boolean,
        val errorMessage: String? = null
    )

    private val _addResult = MutableLiveData<AddResult>()
    val addResult: LiveData<AddResult> = _addResult

    fun save(titulo: String, descripcion: String, imagen: String) {
        if (titulo.isBlank() || descripcion.isBlank() || imagen.isBlank()) {
            _addResult.value = AddResult(false, "Rellena todos los campos")
            return
        }

        val coche = Coche(
            id = System.currentTimeMillis(),
            titulo = titulo,
            descripcion = descripcion,
            imagenUrl = imagen
        )
        addCocheUseCase(coche)
        _addResult.value = AddResult(true)
    }
}
