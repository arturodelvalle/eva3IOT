package com.example.a102_4a_24092025

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoticiaAdapter
    private val listaNoticias = mutableListOf<Noticia>()

    private lateinit var btnAgregar: Button
    private lateinit var btnCerrarSesion: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Firebase
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // Si no hay usuario logueado, volver al login
        if (auth.currentUser == null) {
            irALogin()
            return
        }

        // Referencias UI
        recyclerView = findViewById(R.id.rvNoticias)
        btnAgregar = findViewById(R.id.btnAgregarNoticia)
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion)
        progressBar = findViewById(R.id.progressBarNoticias)

        recyclerView.layoutManager = LinearLayoutManager(this)

        // Adaptador con click para ver detalle
        adapter = NoticiaAdapter(listaNoticias) { noticia ->
            val intent = Intent(this, NewsDetailActivity::class.java)
            intent.putExtra("idNoticia", noticia.id)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        // Botón agregar noticia
        btnAgregar.setOnClickListener {
            startActivity(Intent(this, AddNewsActivity::class.java))
        }

        // Botón cerrar sesión
        btnCerrarSesion.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Cerrar sesión")
                .setMessage("¿Seguro que deseas cerrar la sesión?")
                .setPositiveButton("Sí") { _, _ ->
                    auth.signOut()
                    irALogin()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        // Cargar noticias al iniciar
        cargarNoticias()
    }

    // Refrescar noticias al volver desde Agregar Noticia
    override fun onResume() {
        super.onResume()
        if (::auth.isInitialized && auth.currentUser != null) {
            cargarNoticias()
        }
    }

    private fun cargarNoticias() {
        progressBar.visibility = View.VISIBLE

        db.collection("noticias")
            .orderBy("fecha", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { snapshot ->
                listaNoticias.clear()
                for (doc in snapshot.documents) {
                    val noticia = Noticia(
                        id = doc.id,
                        titulo = doc.getString("titulo") ?: "",
                        resumen = doc.getString("resumen") ?: "",
                        contenido = doc.getString("contenido") ?: "",
                        autor = doc.getString("autor") ?: "",
                        fecha = doc.getString("fecha") ?: "",
                        imagenUrl = doc.getString("imagenUrl") ?: ""   // URL de la imagen
                    )
                    listaNoticias.add(noticia)
                }
                adapter.notifyDataSetChanged()
                progressBar.visibility = View.GONE
            }
            .addOnFailureListener { e ->
                progressBar.visibility = View.GONE
                AlertDialog.Builder(this)
                    .setTitle("Error")
                    .setMessage("No se pudieron cargar las noticias: ${e.message}")
                    .setPositiveButton("Aceptar", null)
                    .show()
            }
    }

    private fun irALogin() {
        Toast.makeText(this, "Debes iniciar sesión nuevamente.", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
