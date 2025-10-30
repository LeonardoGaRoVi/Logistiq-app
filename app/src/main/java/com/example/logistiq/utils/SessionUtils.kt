package com.example.logistiq.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.logistiq.MainActivity
import com.google.firebase.auth.FirebaseAuth

object SessionUtils {

    fun guardarSesion(context: Context, correo: String, proveedor: String) {
        val prefs: SharedPreferences.Editor =
            context.getSharedPreferences(MainActivity.Global.preferencias_compartidas, Context.MODE_PRIVATE).edit()

        prefs.putString("Correo", correo)
        prefs.putString("Proveedor", proveedor)
        prefs.apply()
    }

    fun borrarSesion(context: Context) {
        val prefs: SharedPreferences.Editor =
            context.getSharedPreferences(MainActivity.Global.preferencias_compartidas, Context.MODE_PRIVATE).edit()
        prefs.clear()
        prefs.apply()
        FirebaseAuth.getInstance().signOut()
    }
}
