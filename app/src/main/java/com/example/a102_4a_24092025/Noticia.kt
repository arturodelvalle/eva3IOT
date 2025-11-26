package com.example.a102_4a_24092025

data class Noticia(
    val id: String? = null,
    val titulo: String = "",
    val resumen: String = "",
    val contenido: String = "",
    val autor: String = "",
    val fecha: String = "",
    val imagenUrl: String = ""   // 👈 importante
)
