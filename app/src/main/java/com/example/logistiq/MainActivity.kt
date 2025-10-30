package com.example.logistiq

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    object Global {
        const val preferencias_compartidas = "sharedpreferences"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        verificarSesionAbierta()

        val correo = findViewById<EditText>(R.id.edittext_correo)
        val pass = findViewById<EditText>(R.id.edittext_pass)
        val botonLogin = findViewById<Button>(R.id.boton_logear)
        val botonCrearCuenta = findViewById<Button>(R.id.boton_crear_cuenta)
        val enlaceRecuperar = findViewById<TextView>(R.id.text_recuperar)

        // 🔹 LOGIN
        botonLogin.setOnClickListener {
            val correoTexto = correo.text.toString().trim()
            val passTexto = pass.text.toString().trim()

            if (passTexto.isNotEmpty()) {
                if (correoTexto.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(correoTexto).matches()) {
                    loginFirebase(correoTexto, passTexto)
                } else {
                    Toast.makeText(this, "Formato de correo incorrecto.", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(this, "Escriba la contraseña", Toast.LENGTH_LONG).show()
            }
        }

        // 🔹 CREAR CUENTA
        botonCrearCuenta.setOnClickListener {
            DialogoCrearCuenta().show(supportFragmentManager, null)
        }

        // 🔹 RECUPERAR CONTRASEÑA
        enlaceRecuperar.setOnClickListener {
            val correoTexto = correo.text.toString().trim()
            if (correoTexto.isEmpty()) {
                Toast.makeText(this, "Ingrese su correo para restablecer la contraseña.", Toast.LENGTH_LONG).show()
            } else if (!Patterns.EMAIL_ADDRESS.matcher(correoTexto).matches()) {
                Toast.makeText(this, "Formato de correo incorrecto.", Toast.LENGTH_LONG).show()
            } else {
                FirebaseAuth.getInstance().sendPasswordResetEmail(correoTexto)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "Correo de recuperación enviado.", Toast.LENGTH_LONG).show()
                        } else {
                            Toast.makeText(this, "Error al enviar el correo.", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }
    }

    // 🔹 LOGIN EN FIREBASE
    private fun loginFirebase(correo: String, pass: String) {
        FirebaseAuth.getInstance().signInWithEmailAndPassword(correo, pass)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val intent = Intent(this, Bienvenida::class.java)
                    intent.putExtra("Correo", task.result.user?.email)
                    intent.putExtra("Proveedor", "Usuario/contraseña")
                    startActivity(intent)

                    guardarSesion(task.result.user?.email.toString(), "Usuario/contraseña")
                } else {
                    Toast.makeText(this, "Usuario/contraseña incorrecto(s)", Toast.LENGTH_LONG).show()
                }
            }
    }

    // 🔹 VERIFICAR SESIÓN GUARDADA
    private fun verificarSesionAbierta() {
        val sesionAbierta: SharedPreferences = getSharedPreferences(Global.preferencias_compartidas, MODE_PRIVATE)

        val correo = sesionAbierta.getString("Correo", null)
        val proveedor = sesionAbierta.getString("Proveedor", null)

        if (correo != null && proveedor != null) {
            val intent = Intent(this, Bienvenida::class.java)
            intent.putExtra("Correo", correo)
            intent.putExtra("Proveedor", proveedor)
            startActivity(intent)
        }
    }

    // 🔹 GUARDAR SESIÓN
    private fun guardarSesion(correo: String, proveedor: String) {
        val editor: SharedPreferences.Editor = getSharedPreferences(Global.preferencias_compartidas, MODE_PRIVATE).edit()
        editor.putString("Correo", correo)
        editor.putString("Proveedor", proveedor)
        editor.apply()
    }
}
