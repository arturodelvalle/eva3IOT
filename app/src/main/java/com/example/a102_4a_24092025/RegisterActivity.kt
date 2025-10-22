package com.example.a102_4a_24092025

import android.app.AlertDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegistrar.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Registro")
                .setMessage("Tu cuenta ha sido creada exitosamente.")
                .setPositiveButton("Aceptar", null)
                .show()
        }
    }
}
