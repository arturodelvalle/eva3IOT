package com.example.a102_4a_24092025

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NoticiaAdapter(
    private val noticias: List<Noticia>,
    private val onItemClick: (Noticia) -> Unit
) : RecyclerView.Adapter<NoticiaAdapter.NoticiaViewHolder>() {

    inner class NoticiaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtTitulo: TextView = itemView.findViewById(R.id.txtTituloNoticia)
        val txtAutor: TextView = itemView.findViewById(R.id.txtAutorNoticia)
        val txtFecha: TextView = itemView.findViewById(R.id.txtFechaNoticia)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_noticia, parent, false)
        return NoticiaViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = noticias[position]
        holder.txtTitulo.text = noticia.titulo
        holder.txtAutor.text = noticia.autor
        holder.txtFecha.text = noticia.fecha

        holder.itemView.setOnClickListener {
            onItemClick(noticia)
        }
    }

    override fun getItemCount(): Int = noticias.size
}
