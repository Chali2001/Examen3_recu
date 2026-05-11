package com.chali.examen3recu.adapter

import com.chali.examen3recu.model.Registra

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chali.examen3recu.EstacioDetailActivity
import com.chali.examen3recu.R
import com.chali.examen3recu.model.Estacio

class EstacioRegistreAdapter(private val registre: List<Registra>) :
    RecyclerView.Adapter<EstacioRegistreAdapter.EstacioRegistreViewHolder>() {

    class EstacioRegistreViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvHora: TextView = view.findViewById(R.id.tvHora)
        val tvTemperatura: TextView = view.findViewById(R.id.tvTemperatura)
        val tvHumitat: TextView = view.findViewById(R.id.tvHumitat)
        val tvCo2: TextView = view.findViewById(R.id.tvCo2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EstacioRegistreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_estacio, parent, false)
        return EstacioRegistreViewHolder(view)
    }

    override fun onBindViewHolder(holder: EstacioRegistreViewHolder, position: Int) {
        val registre = registre[position]
        holder.tvHora.text = registre.hora
        holder.tvTemperatura.text = registre.temperatura
        holder.tvHumitat.text = registre.humitat
        holder.tvCo2.text = registre.co2
    }

    override fun getItemCount() = registre.size
}