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

        auth = FirebaseAuth.getInstance()

        // Botón Ingresar (correo + contraseña)
        binding.btnLogin.setOnClickListener {
            val correo = binding.edtUsuario.text.toString().trim()
            val clave = binding.edtClave.text.toString().trim()

            if (correo.isEmpty() || clave.isEmpty()) {
                mostrarDialogo("Campos vacíos", "Debes ingresar tu correo y contraseña.")
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(correo, clave)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Login OK → ir al Home (MainActivity)
                        val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        mostrarDialogo(
                            "Error al iniciar sesión",
                            task.exception?.message ?: "Correo o contraseña incorrectos."
                        )
                    }
                }
        }

        // Ir a recuperar contraseña
        binding.btnRecuperar.setOnClickListener {
            startActivity(Intent(this, RecoverPasswordActivity::class.java))
        }

        // Ir a registrar cuenta
        binding.btnRegistrar.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Botón de Google (por ahora solo informativo, opcional)
        binding.btnLoginGoogle.setOnClickListener {
            mostrarDialogo(
                "Login con Google",
                "Esta opción se puede implementar usando Firebase Authentication con Google. Para la evaluación ya tienes activo el login con correo y contraseña."
            )
        }
    }

    private fun mostrarDialogo(titulo: String, mensaje: String) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}
