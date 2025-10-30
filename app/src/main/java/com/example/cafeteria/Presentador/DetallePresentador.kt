package com.example.cafeteria.Presentador

import com.example.cafeteria.Contrato.Contrato
import com.example.cafeteria.Contrato.DetalleContrato
import com.example.cafeteria.Modelo.VariedadCafe
import com.example.cafeteria.Modelo.cafeModelo

class DetallePresentador(private var view : DetalleContrato.Vista) : DetalleContrato.Presentador {

    private val modelo : Contrato.Modelo = cafeModelo()

    private var cafeActual: VariedadCafe? = null


    override fun cargarDetalles(cafeId: Int) {
        cafeActual = modelo.obtenerPorId(cafeId)

        cafeActual?.let {
                cafe -> view?.mostrarDetallesCafe(cafe)
        }
    }

    override fun onCantidadCambiada(cantidadTexto: String) {
        val cafe = cafeActual ?: return

        if (cantidadTexto.isEmpty()) {
            view?.mostrarTotal("$0.00")
            view?.ocultarError()
            return
        }

        val cantidad = cantidadTexto.toIntOrNull() ?: 0

        if (cantidad > cafe.stock) {
            view?.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            view?.mostrarTotal("$0.00")
        } else {
            view?.ocultarError()
            val total = cantidad * cafe.precio
            view?.mostrarTotal(String.format("$%.2f", total))
        }
    }
}