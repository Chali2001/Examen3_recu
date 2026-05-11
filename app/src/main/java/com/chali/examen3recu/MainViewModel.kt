package com.chali.examen3recu

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chali.examen3recu.api.RetrofitClient
import com.chali.examen3recu.model.Estacio
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _estacio = MutableLiveData<List<Estacio>>()
    val estacio : MutableLiveData<List<Estacio>> = _estacio

    fun getEstacios(){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.getAPI().getAll()
                if(response.isSuccessful){
                    val estacions = response.body()?: emptyList()
                    _estacio.value = estacions
                }
            } catch (e: Exception){
                Log.e("API", "No funciona la API")
            }
        }
    }
}