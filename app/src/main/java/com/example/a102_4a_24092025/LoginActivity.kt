package com.example.a102_4a_24092025

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val usuario = binding.edtUsuario.text.toString()
            val clave = binding.edtClave.text.toString()

            if (usuario == "admin" && clave == "1234") {
                AlertDialog.Builder(this)
                    .setTitle("Inicio de sesión correcto")
                    .setMessage("¡Bienvenido $usuario!")
                    .setPositiveButton("Aceptar") { dialog, _ -> dialog.dismiss() }
                    .show()
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Error")
                    .setMessage("Usuario o contraseña incorrectos.")
                    .setPositiveButton("Intentar nuevamente") { dialog, _ -> dialog.dismiss() }
                    .show()
            }
        }

        binding.btnRecuperar.setOnClickListener {
            startActivity(Intent(this, RecoverPasswordActivity::class.java))
        }

        // Navegar a Registrar Cuenta
        binding.btnRegistrar.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
