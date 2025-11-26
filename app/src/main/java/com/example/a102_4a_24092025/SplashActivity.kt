package com.example.a102_4a_24092025

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivitySplashBinding
import com.google.firebase.auth.FirebaseAuth

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar FirebaseAuth
        auth = FirebaseAuth.getInstance()

        // Esperar 2 segundos y luego decidir a dónde ir
        binding.root.postDelayed({
            val usuarioActual = auth.currentUser
            val intent = if (usuarioActual != null) {
                // Ya hay sesión iniciada -> ir al Home
                Intent(this, MainActivity::class.java)
            } else {
                // No hay sesión -> ir al Login
                Intent(this, LoginActivity::class.java)
            }
            startActivity(intent)
            finish()
        }, 2000)
    }
}
