package com.global.demo.tpandroid_dsmovil

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.global.demo.tpandroid_dsmovil.databinding.ActivityRegisterBinding
import com.google.gson.Gson

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btRegistrar.setOnClickListener {
            val name = binding.etUsuario.text.toString()
            val password = binding.etPassword.text.toString()
            val genero = binding.spGenero.selectedItem.toString()
            val generoPosicion = binding.spGenero.selectedItemPosition
            val aceptaTerminos = binding.cbTerminos.isChecked

            if (name.trim().isNotEmpty()
                && password.length >= 3
                && generoPosicion != 0
                && aceptaTerminos
            ) {
                createPersonIntoSharedPreferences(name, password, genero)
                Toast.makeText(this, "Usuario registrado. Ya podés iniciar sesión", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(
                    this,
                    "Completá usuario, contraseña (mínimo 3), género y aceptá los términos",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun createPersonIntoSharedPreferences(name: String, password: String, genero: String) {
        val preferences = getSharedPreferences("credenciales", MODE_PRIVATE)
        val editor = preferences.edit()

        val person = Persona(name = name, password = password, genero = genero)
        val gson = Gson()

        val personInJsonFormat = gson.toJson(person)

        editor.putString("Persona", personInJsonFormat)
        editor.apply()
    }
}