package com.chali.examen3recu.model

data class EstacioRequest(
    val id: Int,
)
data class Estacio(
    val id: Int,
    val nom: String,
    val ubicacio: String,
    val latitud: Double,
    val longitud: Double
)

data class Registra(
    val id: Int,
    val idesstacio: Int,
    val hora: String,
    val temperatura: Double,
    val humitat: Double,
    val co2: Double
)