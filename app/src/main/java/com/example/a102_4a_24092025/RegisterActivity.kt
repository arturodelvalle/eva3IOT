package com.example.a102_4a_24092025

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityRegisterBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        // Botón registrar
        binding.btnRegistrar.setOnClickListener {
            registrarUsuario()
        }

        // Botón volver al login
        binding.btnVolver.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun registrarUsuario() {
        val nombre = binding.edtNombre.text.toString().trim()
        val correo = binding.edtCorreo.text.toString().trim()
        val clave = binding.edtClave.text.toString().trim()
        val confirmarClave = binding.edtConfirmarClave.text.toString().trim()

        // Validaciones básicas
        if (nombre.isEmpty() || correo.isEmpty() || clave.isEmpty() || confirmarClave.isEmpty()) {
            mostrarDialogo("Campos vacíos", "Debes completar todos los campos.")
            return
        }

        if (clave.length < 6) {
            mostrarDialogo("Contraseña débil", "La contraseña debe tener al menos 6 caracteres.")
            return
        }

        if (clave != confirmarClave) {
            mostrarDialogo("Contraseñas no coinciden", "La contraseña y la confirmación deben ser iguales.")
            return
        }

        // Crear usuario en Firebase Auth
        auth.createUserWithEmailAndPassword(correo, clave)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    // Actualizar nombre del usuario (opcional)
                    val user = auth.currentUser
                    val profileUpdates = UserProfileChangeRequest.Builder()
                        .setDisplayName(nombre)
                        .build()

                    user?.updateProfile(profileUpdates)

                    mostrarDialogo("Registro exitoso", "Tu cuenta ha sido creada correctamente.") {
                        // Después de registrar, ir al Login
                        auth.signOut()
                        val intent = Intent(this, LoginActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                } else {
                    mostrarDialogo(
                        "Error al registrar",
                        task.exception?.message ?: "No se pudo crear la cuenta. Intenta nuevamente."
                    )
                }
            }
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
