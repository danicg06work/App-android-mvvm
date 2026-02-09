package com.example.apptema3danielcazalilla.domain.repository

import androidx.lifecycle.LiveData
import com.example.apptema3danielcazalilla.domain.model.Coche

interface CocheRepository {
    fun observeCoches(): LiveData<List<Coche>>
    fun addCoche(coche: Coche)
    fun updateCoche(coche: Coche): Boolean
    fun removeCoche(id: Long): Boolean
}
