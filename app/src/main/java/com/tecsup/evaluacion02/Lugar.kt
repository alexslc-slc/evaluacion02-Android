package com.tecsup.evaluacion02

import java.io.Serializable

// El modelo de datos, le puse Serializable para pasarlo entre pantallas mas facil
data class Lugar(
    val nombre: String,
    val imagenId: Int,
    val descripcionCorta: String,
    val descripcionLarga: String,
    val descripcionExtra: String = "",
    val mapaId: Int = 0
) : Serializable
