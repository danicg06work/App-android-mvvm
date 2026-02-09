package com.example.apptema3danielcazalilla.presentation.edit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.apptema3danielcazalilla.domain.model.Coche
import com.example.apptema3danielcazalilla.domain.usecase.UpdateCocheUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EditCocheViewModel @Inject constructor(
    private val updateCocheUseCase: UpdateCocheUseCase
) : ViewModel() {

    data class EditResult(
        val success: Boolean,
        val errorMessage: String? = null
    )

    private val _editResult = MutableLiveData<EditResult>()
    val editResult: LiveData<EditResult> = _editResult

    fun save(id: Long, titulo: String, descripcion: String, imagen: String) {
        if (titulo.isBlank() || descripcion.isBlank() || imagen.isBlank()) {
            _editResult.value = EditResult(false, "Rellena todos los campos")
            return
        }

        val coche = Coche(
            id = id,
            titulo = titulo,
            descripcion = descripcion,
            imagenUrl = imagen
        )
        val updated = updateCocheUseCase(coche)
        if (updated) {
            _editResult.value = EditResult(true)
        } else {
            _editResult.value = EditResult(false, "No se pudo actualizar el coche")
        }
    }
}
