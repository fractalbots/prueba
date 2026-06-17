package com.example.stockpro

// MODELO (MVVM): solo guarda datos, sin lógica.
data class Producto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val stockActual: Int
)
