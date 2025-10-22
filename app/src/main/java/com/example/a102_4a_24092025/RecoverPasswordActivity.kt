package com.example.a102_4a_24092025

import android.app.AlertDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityRecoverPasswordBinding

class RecoverPasswordActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRecoverPasswordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecoverPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRecuperar.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Recuperar contraseña")
                .setMessage("Se ha enviado un correo para restablecer tu clave.")
                .setPositiveButton("Aceptar", null)
                .show()
        }
    }
}
