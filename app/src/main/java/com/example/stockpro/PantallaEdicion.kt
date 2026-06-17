package com.example.stockpro

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PantallaEdicion(
    navController: NavController,
    viewModel: StockViewModel,
    productoId: Int
) {
    // Lo leemos del ViewModel. Al tocar +1/-1, este valor se actualiza y el texto se recompone solo.
    val producto = viewModel.obtenerProducto(productoId)

    if (producto == null) {
        Text("Producto no encontrado")
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(producto.nombre, fontSize = 30.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(8.dp))
        Text(producto.descripcion, fontSize = 16.sp, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(24.dp))

        Text("Stock actual", fontSize = 18.sp)
        Text("${producto.stockActual}", fontSize = 64.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { viewModel.actualizarStock(producto.id, producto.stockActual - 1) },
                // VALIDACIÓN: no se permiten inventarios negativos
                enabled = producto.stockActual > 0
            ) {
                Text("- 1", fontSize = 20.sp)
            }
            Button(
                onClick = { viewModel.actualizarStock(producto.id, producto.stockActual + 1) }
            ) {
                Text("+ 1", fontSize = 20.sp)
            }
        }
        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("Guardar y Volver")
        }
    }
}
