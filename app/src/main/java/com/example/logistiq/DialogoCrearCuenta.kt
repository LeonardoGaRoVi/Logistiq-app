package com.example.logistiq

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.logistiq.utils.SessionUtils
import com.google.firebase.auth.FirebaseAuth

class DialogoCrearCuenta : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_dialogo_crear_cuenta, container, false)

        val correo = view.findViewById<EditText>(R.id.edittext_correo)
        val pass = view.findViewById<EditText>(R.id.edittext_pass)
        val botonCrearCuenta = view.findViewById<Button>(R.id.boton_crear_cuenta)

        botonCrearCuenta.setOnClickListener {
            val correoTexto = correo.text.toString().trim()
            val passTexto = pass.text.toString().trim()

            if (passTexto.isNotEmpty()) {
                if (correoTexto.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(correoTexto).matches()) {
                    crearCuentaFirebase(correoTexto, passTexto)
                } else {
                    Toast.makeText(requireContext(), "Formato de correo incorrecto.", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "Escriba la contraseña", Toast.LENGTH_LONG).show()
            }
        }

        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        return view
    }

    private fun crearCuentaFirebase(correo: String, pass: String) {
        FirebaseAuth.getInstance().createUserWithEmailAndPassword(correo, pass)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val intent = Intent(requireContext(), Bienvenida::class.java)
                    intent.putExtra("Correo", task.result.user?.email)
                    intent.putExtra("Proveedor", "Usuario/contraseña")
                    startActivity(intent)

                    // Guardar sesión en SharedPreferences
                    SessionUtils.guardarSesion(requireContext(), correo, "Usuario/contraseña")

                    Toast.makeText(requireContext(), "Cuenta creada correctamente.", Toast.LENGTH_LONG).show()
                    dismiss() // cierra el diálogo
                } else {
                    Toast.makeText(requireContext(), "Contraseña corta o usuario existente.", Toast.LENGTH_LONG).show()
                }
            }
    }
}
