package com.chali.examen3recu

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chali.examen3recu.api.RetrofitClient
import com.chali.examen3recu.model.Estacio
import com.chali.examen3recu.model.EstacioRequest
import com.chali.examen3recu.model.Registra
import kotlinx.coroutines.launch

class EstacioDetallViewModel : ViewModel(){
    private val _detall = MutableLiveData<Estacio>()
    val detall : MutableLiveData<Estacio> = _detall
    private val _registre = MutableLiveData<List<Registra>>()
    val registre : MutableLiveData<List<Registra>> = _registre

    fun getDetall(id: Int){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.getAPI().getDetallEstacio(EstacioRequest(id))
                if (response.isSuccessful){
                    val detall = response.body()
                    if(detall != null){
                        _detall.value = detall
                    }

                }
            } catch (e : Exception){
                Log.e("API", "No funciona API")
            }
        }
    }

    fun getRegistres(idestacio: Int){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.getAPI().getRegistreAvui(idestacio)
                if (response.isSuccessful){
                    val registres = response.body()?: emptyList()
                    _registre.value = registres
                }
            } catch (e : Exception){
                Log.e("API", "No funciona API")
            }
        }
    }
}