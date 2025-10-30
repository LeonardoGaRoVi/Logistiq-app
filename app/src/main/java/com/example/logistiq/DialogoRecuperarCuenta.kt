package com.example.logistiq

import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class DialogoRecuperarCuenta : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        // Crear el layout dinámicamente (puedes hacerlo también con un XML si prefieres)
        val layout = TextInputLayout(requireContext()).apply {
            hint = "Correo electrónico registrado"
            setPadding(50, 40, 50, 0)
        }

        val input = TextInputEditText(requireContext())
        layout.addView(input)

        // Crear el diálogo
        return AlertDialog.Builder(requireContext())
            .setTitle("Recuperar contraseña")
            .setMessage("Introduce el correo con el que creaste tu cuenta. Te enviaremos un enlace para restablecer tu contraseña.")
            .setView(layout)
            .setPositiveButton("Enviar") { _, _ ->
                val correo = input.text.toString().trim()

                if (correo.isEmpty()) {
                    Toast.makeText(requireContext(), "Por favor ingresa tu correo", Toast.LENGTH_SHORT).show()
                } else {
                    // Aquí puedes agregar la lógica real (Firebase Auth, API, etc.)
                    Toast.makeText(requireContext(), "Se envió un enlace de recuperación a $correo", Toast.LENGTH_LONG).show()
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
    }
}
