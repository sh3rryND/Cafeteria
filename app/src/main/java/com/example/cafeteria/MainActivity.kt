package com.example.cafeteria

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cafeteria.Contrato.Contrato
import com.example.cafeteria.Presentador.Presentadorr
import com.example.cafeteria.VIsta.VerDetalles

class MainActivity : AppCompatActivity() , Contrato.Vista {

    private lateinit var presenter: Contrato.Presentador

    // Los componentes de la UI
    private lateinit var spinnerr: Spinner
    private lateinit var btnVerDetalles: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        presenter = Presentadorr(this)

        spinnerr = findViewById(R.id.spnOpcion)
        btnVerDetalles = findViewById(R.id.btnIr)

        btnVerDetalles.setOnClickListener {
            presenter.VerDetallesClick()
        }

        spinnerr.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presenter.CafeSeleccionado(position)
            }


        override fun onNothingSelected(parent: AdapterView<*>?) {
            // No hace nada
        }
    }
            presenter.cargarCafes()

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun mostrarNombresCafes(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerr.adapter = adapter
    }

    override fun navegarADetalles(cafeId: Int) {
        val intent = Intent(this, VerDetalles::class.java)
        intent.putExtra(VerDetalles.EXTRA_CAFE_ID, cafeId)
        startActivity(intent)
    }
}
