package com.example.logistiq

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.util.Patterns
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.google.firebase.auth.FirebaseAuth

class DialogoRecuperarPass : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val view = inflater.inflate(R.layout.dialogo_recuperar_pass, null)

        val inputCorreo = view.findViewById<EditText>(R.id.edit_correo_recuperar)

        builder.setView(view)
            .setTitle("Recuperar contraseña")
            .setMessage("Introduce tu correo para recibir el enlace de recuperación.")
            .setPositiveButton("Enviar") { _, _ ->
                val correo = inputCorreo.text.toString().trim()

                if (correo.isEmpty()) {
                    Toast.makeText(context, "Por favor ingresa tu correo.", Toast.LENGTH_LONG).show()
                    return@setPositiveButton
                }

                if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                    Toast.makeText(context, "Formato de correo inválido.", Toast.LENGTH_LONG).show()
                    return@setPositiveButton
                }

                FirebaseAuth.getInstance().sendPasswordResetEmail(correo)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(context, "Correo de recuperación enviado.", Toast.LENGTH_LONG).show()
                        } else {
                            Toast.makeText(context, "Error al enviar el correo. Verifique el correo ingresado.", Toast.LENGTH_LONG).show()
                        }
                    }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.dismiss()
            }

        return builder.create()
    }
}
