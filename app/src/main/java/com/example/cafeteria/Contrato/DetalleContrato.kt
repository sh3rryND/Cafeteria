package com.example.cafeteria.Contrato

import com.example.cafeteria.Modelo.VariedadCafe

interface DetalleContrato {
    interface Vista{
        fun mostrarDetallesCafe(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }
    interface Presentador{
        fun cargarDetalles(cafeId: Int)
        fun onCantidadCambiada(cantidadTexto: String)
    }
}