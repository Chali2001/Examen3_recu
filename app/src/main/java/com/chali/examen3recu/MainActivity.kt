package com.chali.examen3recu

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chali.examen3recu.adapter.EstacioAdapter
import com.chali.examen3recu.model.Estacio

class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels()

    private lateinit var recyclerView : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setSupportActionBar(findViewById(R.id.toolbar))

        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.estacio.observe(this) {estacios ->
            mostrarEstacios(estacios)
            val intent = Intent(this, EstacioDetailActivity::class.java)
            intent.putExtra("idestacio", estacios.id)
            startActivity(intent)
        }


        viewModel.getEstacios()

    }
    private fun mostrarEstacios(estacios: List<Estacio>){
        if(estacios != null) {
            recyclerView.visibility = View.VISIBLE

            recyclerView.adapter = EstacioAdapter(estacios)
        } else {
            Log.e("RV", "No es veu el recyclerview")
        }
    }

}