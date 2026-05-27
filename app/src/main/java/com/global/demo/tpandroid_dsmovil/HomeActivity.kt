package com.global.demo.tpandroid_dsmovil

import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.global.demo.tpandroid_dsmovil.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        toggle = ActionBarDrawerToggle(
            this,
            binding.drawyerLayout,
            binding.toolbar,
            R.string.abrir_drawer,
            R.string.cerrar_drawer
        )
        binding.drawyerLayout.addDrawerListener(toggle)
        toggle.syncState()

        val nombreUsuario = intent.getStringExtra("USERNAME") ?: "Usuario"
        val headerView = binding.navigationView.getHeaderView(0)
        val tvUser = headerView.findViewById<TextView>(R.id.tvUser)
        tvUser.text = nombreUsuario

        binding.navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_item_one -> binding.tvContenido.text = "Explorar perfiles 💜"
                R.id.nav_item_two -> binding.tvContenido.text = "Mis conexiones 💌"
                R.id.nav_item_three -> binding.tvContenido.text = "Mi perfil 👤"
            }
            binding.drawyerLayout.closeDrawer(GravityCompat.START)
            true
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (toggle.onOptionsItemSelected(item)) return true
        return super.onOptionsItemSelected(item)
    }
}