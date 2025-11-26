package com.example.a102_4a_24092025

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityAddNewsBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddNewsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNewsBinding
    private lateinit var db: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddNewsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        // Guardar noticia
        binding.btnGuardarNoticia.setOnClickListener {
            guardarNoticia()
        }

        // Volver al Home sin guardar
        binding.btnCancelarNoticia.setOnClickListener {
            finish()
        }
    }

    private fun guardarNoticia() {
        val titulo = binding.edtTitulo.text.toString().trim()
        val resumen = binding.edtResumen.text.toString().trim()
        val contenido = binding.edtContenido.text.toString().trim()
        val autor = binding.edtAutor.text.toString().trim()
        val imagenUrl = binding.edtImagenUrl.text.toString().trim()   // URL pegada por el usuario
        val fecha = obtenerFechaActual()

        // Obligatorios
        if (titulo.isEmpty() || resumen.isEmpty() || contenido.isEmpty() || autor.isEmpty()) {
            mostrarDialogo("Campos vacíos", "Debes completar todos los campos obligatorios.")
            return
        }

        // (Opcional) Validar formato básico de URL si el usuario escribió algo
        val imagenFinal = if (imagenUrl.isNotEmpty() && !imagenUrl.startsWith("http")) {
            // Si el usuario escribió cualquier cosa que no sea URL, la ignoramos
            ""
        } else {
            imagenUrl
        }

        val noticia = hashMapOf(
            "titulo" to titulo,
            "resumen" to resumen,
            "contenido" to contenido,
            "autor" to autor,
            "fecha" to fecha,
            "imagenUrl" to imagenFinal,                  // se guarda aquí
            "uidUsuario" to (auth.currentUser?.uid ?: "")
        )

        db.collection("noticias")
            .add(noticia)
            .addOnSuccessListener {
                mostrarDialogo("Noticia creada", "La noticia se ha guardado correctamente.") {
                    finish()    // volver al Home
                }
            }
            .addOnFailureListener { e ->
                mostrarDialogo("Error", "No se pudo guardar la noticia: ${e.message}")
            }
    }

    private fun obtenerFechaActual(): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    private fun mostrarDialogo(
        titulo: String,
        mensaje: String,
        onOk: (() -> Unit)? = null
    ) {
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
