package com.example.a102_4a_24092025

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.a102_4a_24092025.databinding.ActivityNewsDetailBinding
import com.google.firebase.firestore.FirebaseFirestore

class NewsDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNewsDetailBinding
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewsDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = FirebaseFirestore.getInstance()

        val idNoticia = intent.getStringExtra("idNoticia")

        if (idNoticia.isNullOrEmpty()) {
            mostrarDialogo("Error", "No se pudo identificar la noticia.")
            finish()
            return
        }

        binding.progressBarDetalle.visibility = View.VISIBLE

        db.collection("noticias")
            .document(idNoticia)
            .get()
            .addOnSuccessListener { doc ->
                binding.progressBarDetalle.visibility = View.GONE

                if (doc.exists()) {
                    binding.txtTituloDetalle.text = doc.getString("titulo") ?: ""
                    binding.txtAutorDetalle.text = doc.getString("autor") ?: ""
                    binding.txtFechaDetalle.text = doc.getString("fecha") ?: ""
                    binding.txtContenidoDetalle.text = doc.getString("contenido") ?: ""
                } else {
                    mostrarDialogo("No encontrado", "La noticia ya no existe.")
                    finish()
                }
            }
            .addOnFailureListener { e ->
                binding.progressBarDetalle.visibility = View.GONE
                mostrarDialogo("Error", "No se pudo cargar la noticia: ${e.message}")
                finish()
            }

        binding.btnVolverHome.setOnClickListener {
            finish()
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
