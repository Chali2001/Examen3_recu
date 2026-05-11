package com.chali.examen3recu.api

import com.chali.examen3recu.model.Estacio
import com.chali.examen3recu.model.EstacioRequest
import com.chali.examen3recu.model.Registra
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("estacions")
    suspend fun getAll() : Response<List<Estacio>>

    @POST("estacions/detall")
    suspend fun getDetallEstacio(@Body estacioRequest: EstacioRequest): Response<Estacio>


    @GET("estacions/{id}/registres/avui")
    suspend fun getRegistreAvui(@Path ("idregistre")idregistre : Int): Response<List<Registra>>

}