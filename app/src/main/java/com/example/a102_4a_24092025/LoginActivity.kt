package com.example.a102_4a_24092025

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar FirebaseAuth
        auth = FirebaseAuth.getInstance()

        // BOTÓN LOGIN (email + contraseña en Firebase)
        binding.btnLogin.setOnClickListener {
            val email = binding.edtUsuario.text.toString().trim()
            val password = binding.edtClave.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                mostrarDialogo(
                    titulo = "Campos vacíos",
                    mensaje = "Debes ingresar correo y contraseña."
                )
            } else {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            mostrarDialogo(
                                titulo = "Inicio de sesión correcto",
                                mensaje = "¡Bienvenido!"
                            ) { irAlHome() }
                        } else {
                            mostrarDialogo(
                                titulo = "Error",
                                mensaje = "Usuario o contraseña incorrectos o no registrados."
                            )
                        }
                    }
            }
        }

        // BOTÓN RECUPERAR
        binding.btnRecuperar.setOnClickListener {
            startActivity(Intent(this, RecoverPasswordActivity::class.java))
        }

        // BOTÓN REGISTRAR
        binding.btnRegistrar.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // (Opcional) BOTÓN LOGIN CON GOOGLE
        // binding.btnLoginGoogle.setOnClickListener {
        //     iniciarLoginConGoogle()
        // }
    }

    private fun irAlHome() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() // Para que no vuelva al login con el botón atrás
    }

    private fun mostrarDialogo(titulo: String, mensaje: String, onOk: (() -> Unit)? = null) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("Aceptar") { dialog, _ ->
                dialog.dismiss()
                onOk?.invoke()
            }
            .show()
    }
}
