package com.example.cafeteria.VIsta

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cafeteria.Contrato.DetalleContrato
import com.example.cafeteria.Modelo.VariedadCafe
import com.example.cafeteria.Presentador.DetallePresentador

class VerDetalles : AppCompatActivity(), DetalleContrato.Vista{
    companion object {
        const val EXTRA_CAFE_ID = "extra_cafe_id"
    }
    private lateinit var presenter: DetalleContrato.Presentador
    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var etCantidad: EditText
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_detalles)

        presenter = DetallePresentador(this)

        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        etCantidad = findViewById(R.id.etCantidad)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)

        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                presenter.onCantidadCambiada(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        val cafeId = intent.getIntExtra(EXTRA_CAFE_ID, -1)
        if (cafeId != -1) {
            presenter.cargarDetalles(cafeId)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun mostrarDetallesCafe(cafe: VariedadCafe) {
        tvNombre.text = cafe.nombre
        tvDescripcion.text = cafe.descripcion
        tvPrecio.text = String.format("Precio: $%.2f", cafe.precio)
        tvStock.text = "Stock disponible: ${cafe.stock}"
    }

    override fun mostrarTotal(total: String) {
        tvTotal.text = "Total a pagar: $total"
    }

    override fun mostrarError(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = View.VISIBLE
    }

    override fun ocultarError() {
        tvError.visibility = View.GONE
    }
}