package com.example.a102_4a_24092025

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class NoticiaAdapter(
    private val noticias: List<Noticia>,
    private val onItemClick: (Noticia) -> Unit
) : RecyclerView.Adapter<NoticiaAdapter.NoticiaViewHolder>() {

    inner class NoticiaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgNoticia: ImageView = itemView.findViewById(R.id.imgNoticia)      // 👈 NUEVO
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

        // 👇 Cargar imagen desde la URL (si viene algo)
        if (noticia.imagenUrl.isNotBlank()) {
            Glide.with(holder.itemView.context)
                .load(noticia.imagenUrl)
                .centerCrop()
                .placeholder(R.drawable.ic_launcher_background) // mientras carga
                .error(R.drawable.ic_launcher_background)       // si falla
                .into(holder.imgNoticia)
        } else {
            // Sin URL → placeholder
            holder.imgNoticia.setImageResource(R.drawable.ic_launcher_background)
        }

        holder.itemView.setOnClickListener {
            onItemClick(noticia)
        }
    }

    override fun getItemCount(): Int = noticias.size
}
