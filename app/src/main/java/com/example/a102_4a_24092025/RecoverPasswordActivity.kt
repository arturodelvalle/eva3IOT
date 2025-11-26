package com.example.a102_4a_24092025

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityRecoverPasswordBinding
import com.google.firebase.firestore.FirebaseFirestore
import kotlin.random.Random
import android.content.Intent


class RecoverPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecoverPasswordBinding
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding.btnVolver.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding = ActivityRecoverPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = FirebaseFirestore.getInstance()

        binding.btnRecuperar.setOnClickListener {
            val correo = binding.edtCorreo.text.toString().trim()   // ajusta edtCorreo al id real de tu EditText

            if (correo.isEmpty()) {
                mostrarDialogo("Campo vacío", "Debes ingresar tu correo.")
                return@setOnClickListener
            }

            // 1) Buscar usuario en Firestore
            db.collection("usuarios")
                .whereEqualTo("email", correo)
                .get()
                .addOnSuccessListener { snapshot ->
                    if (snapshot.isEmpty) {
                        mostrarDialogo(
                            "Usuario no encontrado",
                            "No existe un usuario registrado con ese correo."
                        )
                    } else {
                        // 2) Generar nueva contraseña
                        val nuevaClave = generarClaveAleatoria()

                        // Tomamos el primer documento que coincide
                        val docRef = snapshot.documents.first().reference

                        // 3) Actualizar la contraseña en Firestore
                        docRef.update("password", nuevaClave)
                            .addOnSuccessListener {
                                // 4) Mostrar nueva contraseña en pantalla
                                mostrarDialogo(
                                    "Contraseña restablecida",
                                    "Tu nueva contraseña es:\n\n$nuevaClave\n\nGuárdala en un lugar seguro."
                                )
                            }
                            .addOnFailureListener { e ->
                                mostrarDialogo(
                                    "Error",
                                    "No se pudo actualizar la contraseña: ${e.message}"
                                )
                            }
                    }
                }
                .addOnFailureListener { e ->
                    mostrarDialogo(
                        "Error",
                        "Ocurrió un problema al buscar el usuario: ${e.message}"
                    )
                }
        }
    }

    private fun generarClaveAleatoria(longitud: Int = 8): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        return (1..longitud)
            .map { chars[Random.nextInt(chars.length)] }
            .joinToString("")
    }

    private fun mostrarDialogo(titulo: String, mensaje: String) {
        AlertDialog.Builder(this)
            .setTitle(titulo)
            .setMessage(mensaje)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}
