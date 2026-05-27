package com.global.demo.tpandroid_dsmovil

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.global.demo.tpandroid_dsmovil.databinding.ActivityMainBinding
import com.google.gson.Gson

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btLogin.setOnClickListener {
            val name = binding.etUsuario.text.toString()
            val password = binding.etPassword.text.toString()

            if (name.trim().isNotEmpty() && password.length >= 3) {
                verificarCredenciales(name, password)
            } else {
                Toast.makeText(
                    this,
                    "Completá usuario y una contraseña de al menos 3 caracteres",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.btirRegistro.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun verificarCredenciales(name: String, password: String) {
        val preferences = getSharedPreferences("credenciales", MODE_PRIVATE)
        val personInJsonFormat = preferences.getString("Persona", null)

        if (personInJsonFormat == null) {
            Toast.makeText(this, "No hay usuarios registrados. Registrate primero", Toast.LENGTH_SHORT).show()
            return
        }

        val gson = Gson()
        val personGuardada = gson.fromJson(personInJsonFormat, Persona::class.java)

        if (name == personGuardada.name && password == personGuardada.password) {
            Toast.makeText(this, "Bienvenido $name", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            //finish()
        } else {
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
        }
    }
}