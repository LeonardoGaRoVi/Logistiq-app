package com.example.logistiq

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class PoliticaPrivacidadActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_politica_privacidad)

        // Opcional: añadir un botón de "Atrás" en la barra de acción
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    // Opcional: manejar el clic en el botón de "Atrás"
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
