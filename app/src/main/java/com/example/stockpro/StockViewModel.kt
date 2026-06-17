package com.example.stockpro

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

// VIEWMODEL (MVVM): el "cerebro". Aquí viven los datos y TODA la lógica/cálculos.
class StockViewModel : ViewModel() {

    // Lista REACTIVA: cuando cambia, Compose recompone solo las pantallas que la leen.
    val productos = mutableStateListOf(
        Producto(1, "Taladro Bosch GSB 550", "Taladro percutor 550W con maletín", 120.50, 8),
        Producto(2, "Martillo Stanley", "Martillo de uña 16oz mango de fibra", 15.75, 3),
        Producto(3, "Caja de Tornillos 1\"", "Caja x100 tornillos autorroscantes", 5.25, 0),
        Producto(4, "Cinta Métrica 5m", "Flexómetro 5m con freno", 8.90, 12),
        Producto(5, "Guantes de Seguridad", "Guantes anticorte talla L", 4.50, 2),
        Producto(6, "Casco Industrial", "Casco de protección norma ANSI", 22.00, 0),
        Producto(7, "Destornillador Phillips", "Destornillador estrella mango ergonómico", 6.30, 15)
    )

    // Devuelve un producto por su id (o null si no existe)
    fun obtenerProducto(id: Int): Producto? {
        return productos.find { it.id == id }
    }

    // Actualiza el stock: reemplazamos el item con una copia -> dispara recomposición
    fun actualizarStock(id: Int, nuevaCantidad: Int) {
        val indice = productos.indexOfFirst { it.id == id }
        if (indice != -1) {
            productos[indice] = productos[indice].copy(stockActual = nuevaCantidad)
        }
    }

    // Fórmula: sumatoria de (precio * stock) de todos los productos
    fun calcularValorTotalInventario(): Double {
        return productos.sumOf { it.precio * it.stockActual }
    }

    // Productos en riesgo: stock menor a 5
    fun obtenerProductosEnRiesgo(): List<Producto> {
        return productos.filter { it.stockActual < 5 }
    }

    // Cuántos productos tienen stock en cero
    fun contarProductosEnCero(): Int {
        return productos.count { it.stockActual == 0 }
    }
}
