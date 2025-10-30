package com.example.cafeteria.Contrato

import com.example.cafeteria.Modelo.VariedadCafe

interface Contrato {
    interface Vista{
        fun mostrarNombresCafes(nombres: List<String>)
        fun navegarADetalles(cafeId: Int)
    }
    interface Modelo{
        fun obtenerVariedadesDeCafe(): List<VariedadCafe>
        fun obtenerPorId(id:Int): VariedadCafe?
    }
    interface Presentador{
        fun cargarCafes()
        fun CafeSeleccionado(posicion: Int)
        fun VerDetallesClick()
    }
}