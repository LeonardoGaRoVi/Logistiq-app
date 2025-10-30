package com.example.logistiq

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.logistiq.utils.SessionUtils
import com.google.android.material.switchmaterial.SwitchMaterial

class ConfigFragment : Fragment() {

    private lateinit var switchNotificaciones: SwitchMaterial
    private lateinit var grupoTema: RadioGroup
    private lateinit var prefs: SharedPreferences

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_config, container, false)

        switchNotificaciones = view.findViewById(R.id.switch_notificaciones)
        grupoTema = view.findViewById(R.id.grupo_tema)
        prefs = requireActivity().getSharedPreferences("preferencias_config", Context.MODE_PRIVATE)

        cargarPreferencias()

        // --- Listeners ---
        switchNotificaciones.setOnCheckedChangeListener { _, isChecked ->
            guardarPreferenciaNotificaciones(isChecked)
        }

        grupoTema.setOnCheckedChangeListener { _, checkedId ->
            val tema = when (checkedId) {
                R.id.tema_claro -> AppCompatDelegate.MODE_NIGHT_NO
                R.id.tema_oscuro -> AppCompatDelegate.MODE_NIGHT_YES
                else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }
            guardarPreferenciaTema(tema)
            AppCompatDelegate.setDefaultNightMode(tema)
        }

        view.findViewById<TextView>(R.id.opcion_cambiar_pass).setOnClickListener {
            DialogoRecuperarPass().show(parentFragmentManager, null)
        }

        view.findViewById<TextView>(R.id.opcion_cerrar_sesion).setOnClickListener {
            SessionUtils.borrarSesion(requireContext())
            val intent = Intent(requireContext(), MainActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        view.findViewById<TextView>(R.id.opcion_politica_privacidad).setOnClickListener {
            val intent = Intent(requireContext(), PoliticaPrivacidadActivity::class.java)
            startActivity(intent)
        }

        return view
    }

    private fun cargarPreferencias() {
        val notificacionesActivas = prefs.getBoolean("notificaciones_activas", true)
        switchNotificaciones.isChecked = notificacionesActivas

        val temaGuardado = prefs.getInt("tema_app", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        when (temaGuardado) {
            AppCompatDelegate.MODE_NIGHT_NO -> view?.findViewById<RadioButton>(R.id.tema_claro)?.isChecked = true
            AppCompatDelegate.MODE_NIGHT_YES -> view?.findViewById<RadioButton>(R.id.tema_oscuro)?.isChecked = true
            else -> view?.findViewById<RadioButton>(R.id.tema_sistema)?.isChecked = true
        }
    }

    private fun guardarPreferenciaNotificaciones(activas: Boolean) {
        prefs.edit().putBoolean("notificaciones_activas", activas).apply()
    }

    private fun guardarPreferenciaTema(tema: Int) {
        prefs.edit().putInt("tema_app", tema).apply()
    }
}
