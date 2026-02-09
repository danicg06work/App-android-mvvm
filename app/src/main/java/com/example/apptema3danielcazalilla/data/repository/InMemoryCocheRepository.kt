package com.example.apptema3danielcazalilla.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.apptema3danielcazalilla.domain.model.Coche
import com.example.apptema3danielcazalilla.domain.repository.CocheRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryCocheRepository @Inject constructor() : CocheRepository {

    private val coches = mutableListOf<Coche>()
    private val cochesLiveData = MutableLiveData<List<Coche>>()

    init {
        if (coches.isEmpty()) {
            coches.addAll(
                listOf(
                    Coche(
                        id = 1L,
                        titulo = "MCLAREN P1",
                        descripcion = "EL HIBRIDO DEFINITIVO: Potencia de Formula 1 con tecnologia hibrida.",
                        imagenUrl = "https://images7.alphacoders.com/494/thumb-1920-494661.jpg"
                    ),
                    Coche(
                        id = 2L,
                        titulo = "MCLAREN 720S",
                        descripcion = "EL SUPERCAR MODERNO: Diseno futurista y prestaciones extremas.",
                        imagenUrl = "https://mclaren-web.s3.eu-west-2.amazonaws.com/1952/mclaren-world-of-mclaren-wallpapers-720s-gallery-2.jpg"
                    )
                )
            )
        }
        emit()
    }

    override fun observeCoches(): LiveData<List<Coche>> = cochesLiveData

    override fun addCoche(coche: Coche) {
        coches.add(coche)
        emit()
    }

    override fun updateCoche(coche: Coche): Boolean {
        val index = coches.indexOfFirst { it.id == coche.id }
        if (index == -1) {
            return false
        }
        coches[index] = coche
        emit()
        return true
    }

    override fun removeCoche(id: Long): Boolean {
        val removed = coches.removeAll { it.id == id }
        if (removed) {
            emit()
        }
        return removed
    }

    private fun emit() {
        cochesLiveData.value = coches.toList()
    }
}
