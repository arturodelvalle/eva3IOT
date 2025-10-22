package com.example.a102_4a_24092025

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Campos de login
        val txtUsuario = findViewById<EditText>(R.id.txtUsuario)
        val txtClave = findViewById<EditText>(R.id.txtClave)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRecuperar = findViewById<Button>(R.id.btnRecuperar)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnLogin.setOnClickListener {
            val usuario = txtUsuario.text.toString()
            val clave = txtClave.text.toString()

            if (usuario == "admin" && clave == "1234") {
                AlertDialog.Builder(this)
                    .setTitle("Inicio de sesión correcto")
                    .setMessage("¡Bienvenido $usuario!")
                    .setPositiveButton("Aceptar") { d, _ -> d.dismiss() }
                    .show()
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Error")
                    .setMessage("Usuario o contraseña incorrectos.")
                    .setPositiveButton("Intentar nuevamente") { d, _ -> d.dismiss() }
                    .show()
            }
        }

        btnRecuperar.setOnClickListener {
            val intent = Intent(this, RecoverPasswordActivity::class.java)
            startActivity(intent)
        }

        btnRegistrar.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
