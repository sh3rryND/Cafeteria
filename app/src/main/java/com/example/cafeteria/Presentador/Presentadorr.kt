package com.example.cafeteria.Presentador

import com.example.cafeteria.Contrato.Contrato
import com.example.cafeteria.Modelo.VariedadCafe
import com.example.cafeteria.Modelo.cafeModelo

class Presentadorr(private var view: Contrato.Vista) : Contrato.Presentador {

    private val modelo: Contrato.Modelo = cafeModelo()

    private var cafes: List<VariedadCafe> = emptyList()

    private var cafeSeleccionadoId: Int = -1
    override fun cargarCafes() {
        cafes = modelo.obtenerVariedadesDeCafe()
        val nombres = cafes.map { it.nombre }

        view.mostrarNombresCafes(nombres)
        if (cafes.isNotEmpty()) {
            cafeSeleccionadoId = cafes[0].id
        }
    }

    override fun CafeSeleccionado(posicion: Int) {
        if (posicion >= 0 && posicion < cafes.size) {
            cafeSeleccionadoId = cafes[posicion].id
        }
    }

    override fun VerDetallesClick() {
        if (cafeSeleccionadoId != -1) {
            view?.navegarADetalles(cafeSeleccionadoId)
        }
    }
}