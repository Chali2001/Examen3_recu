package com.chali.examen3recu

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chali.examen3recu.adapter.EstacioRegistreAdapter
import com.chali.examen3recu.model.Registra

class EstacioDetailActivity : AppCompatActivity() {
    private val viewModel: EstacioDetallViewModel by viewModels()

    private lateinit var tvNom: TextView
    private lateinit var tvUbicacio: TextView
    private lateinit var tvCoordenades: TextView
    private lateinit var recyclerView: RecyclerView

    private var idestacio: Int = -1


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_estacio_detail)

        tvNom = findViewById(R.id.tvNom)
        tvUbicacio = findViewById(R.id.tvNom)
        tvCoordenades = findViewById(R.id.tvCoordenades)
        recyclerView = findViewById(R.id.recyclerViewRegistres)

        idestacio = intent.getIntExtra("idestacio", -1)

        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.registre.observe(this) { registras ->
            mostrarRegistres(registras)
        }
        viewModel.getRegistres(idestacio)

    }

    private fun mostrarRegistres(registre: List<Registra>){
        if (registre != null) {
            recyclerView.visibility = View.VISIBLE

            recyclerView.adapter = EstacioRegistreAdapter(registre)
        }
    }
}