package com.example.a102_4a_24092025

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityRegisterBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import android.content.Intent


class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding.btnVolver.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        binding.btnRegistrar.setOnClickListener {
            val nombre = binding.edtNombre.text.toString().trim()
            val correo = binding.edtCorreo.text.toString().trim()
            val clave = binding.edtClave.text.toString().trim()
            val confirmarClave = binding.edtConfirmarClave.text.toString().trim()

            // Validaciones básicas
            if (nombre.isEmpty() || correo.isEmpty() || clave.isEmpty() || confirmarClave.isEmpty()) {
                mostrarDialogo("Campos vacíos", "Debes completar todos los campos.")
                return@setOnClickListener
            }

            if (clave.length < 6) {
                mostrarDialogo("Contraseña insegura", "La contraseña debe tener al menos 6 caracteres.")
                return@setOnClickListener
            }

            if (clave != confirmarClave) {
                mostrarDialogo("Contraseñas distintas", "La contraseña y la confirmación no coinciden.")
                return@setOnClickListener
            }

            // Crear usuario en Firebase Authentication
            auth.createUserWithEmailAndPassword(correo, clave)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = auth.currentUser
                        val uid = user?.uid

                        // Guardar datos adicionales en Firestore
                        if (uid != null) {
                            val datosUsuario = hashMapOf(
                                "uid" to uid,
                                "nombre" to nombre,
                                "email" to correo,
                                // OJO: en la vida real no se guarda la clave así,
                                // pero para la evaluación la usamos para RecoverPasswordActivity.
                                "password" to clave
                            )

                            db.collection("usuarios")
                                .document(uid)
                                .set(datosUsuario)
                                .addOnSuccessListener {
                                    mostrarDialogo(
                                        "Registro exitoso",
                                        "Tu cuenta ha sido creada correctamente."
                                    ) {
                                        // Volver a Login
                                        finish()
                                    }
                                }
                                .addOnFailureListener { e ->
                                    mostrarDialogo(
                                        "Error",
                                        "El usuario se creó en Auth, pero falló al guardar en Firestore: ${e.message}"
                                    )
                                }
                        } else {
                            mostrarDialogo(
                                "Error",
                                "No se pudo obtener la información del usuario creado."
                            )
                        }
                    } else {
                        mostrarDialogo(
                            "Error al registrar",
                            task.exception?.message ?: "Ocurrió un error inesperado."
                        )
                    }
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
