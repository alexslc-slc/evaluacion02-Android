package com.tecsup.evaluacion02

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Agregamos un parametro para la funcion de click
class LugarAdapter(
    private val listaLugares: List<Lugar>,
    private val alDarClick: (Lugar) -> Unit
) : RecyclerView.Adapter<LugarAdapter.LugarViewHolder>() {

    class LugarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitulo: TextView = itemView.findViewById(R.id.tvTitulo)
        val ivLugar: ImageView = itemView.findViewById(R.id.ivLugar)
        val tvDescCorta: TextView = itemView.findViewById(R.id.tvDescCorta)
        val tvDescLarga: TextView = itemView.findViewById(R.id.tvDescLarga)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LugarViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_lugar, parent, false)
        return LugarViewHolder(vista)
    }

    override fun onBindViewHolder(holder: LugarViewHolder, position: Int) {
        val lugar = listaLugares[position]
        holder.tvTitulo.text = lugar.nombre
        holder.ivLugar.setImageResource(lugar.imagenId)
        holder.tvDescCorta.text = lugar.descripcionCorta
        holder.tvDescLarga.text = lugar.descripcionLarga

        // Hacemos que toda la celda responda al click
        holder.itemView.setOnClickListener { alDarClick(lugar) }
    }

    override fun getItemCount(): Int = listaLugares.size
}
