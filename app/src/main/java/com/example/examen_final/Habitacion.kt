package com.example.examen_final

data class Habitacion(
    val nombre: String,
    val descripcion: String,
    val precioPorNoche: Double,
    val capacidad: Int,
    val disponible: Boolean
)