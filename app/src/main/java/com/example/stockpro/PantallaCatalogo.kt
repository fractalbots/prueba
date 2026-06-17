package com.example.stockpro

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PantallaCatalogo(
    navController: NavController,
    viewModel: StockViewModel,
    nombreOperario: String
) {
    var soloStockCritico by remember { mutableStateOf(false) }

    // Leemos del ViewModel: si cambia el stock, esta lista se recalcula y la UI se recompone sola.
    val listaMostrada = if (soloStockCritico) {
        viewModel.obtenerProductosEnRiesgo()
    } else {
        viewModel.productos
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = { navController.navigate("reporte") }) {
                Text("Ver Reporte")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Operario: $nombreOperario", fontSize = 20.sp, fontWeight = FontWeight.Bold)

            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { soloStockCritico = false }) { Text("Ver Todo") }
                OutlinedButton(onClick = { soloStockCritico = true }) { Text("Stock Crítico") }
            }

            LazyColumn {
                items(listaMostrada) { producto ->
                    ItemProducto(producto, navController)
                }
            }
        }
    }
}

@Composable
fun ItemProducto(producto: Producto, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            // Tarjeta clickeable: navega a edición pasando el id del producto
            .clickable { navController.navigate("edicion/${producto.id}") },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(producto.nombre, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Precio: $${producto.precio}")
            Text(
                "Stock: ${producto.stockActual}",
                // En ROJO si el stock es crítico (menor a 5)
                color = if (producto.stockActual < 5) Color.Red else Color.Unspecified,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
