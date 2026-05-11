package com.chali.examen3recu.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chali.examen3recu.EstacioDetailActivity
import com.chali.examen3recu.R
import com.chali.examen3recu.model.Estacio

class EstacioAdapter(private val estacio: List<Estacio>) :
    RecyclerView.Adapter<EstacioAdapter.EstacioViewHolder>() {

    class EstacioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNom: TextView = view.findViewById(R.id.tvNom)
        val tvUbicacio: TextView = view.findViewById(R.id.tvUbicacio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EstacioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_estacio, parent, false)
        return EstacioViewHolder(view)
    }

    override fun onBindViewHolder(holder: EstacioViewHolder, position: Int) {
        val estacio = estacio[position]
        holder.tvNom.text = estacio.nom

        holder.tvUbicacio.text = estacio.ubicacio



    }

    override fun getItemCount() = estacio.size
}