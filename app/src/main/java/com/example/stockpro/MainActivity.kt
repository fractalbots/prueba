package com.example.stockpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavegacion()
                }
            }
        }
    }
}

@Composable
fun AppNavegacion() {
    val navController = rememberNavController()

    // ViewModel COMPARTIDO: se crea UNA sola vez y se pasa la MISMA instancia a cada pantalla.
    // Por eso al cambiar el stock en una pantalla, las demás ven el cambio al instante.
    val stockViewModel: StockViewModel = viewModel()

    NavHost(navController = navController, startDestination = "ingreso") {

        // Pantalla 1
        composable("ingreso") {
            PantallaIngreso(navController)
        }

        // Pantalla 2 -> recibe el nombre del operario como argumento
        composable(
            route = "catalogo/{nombre}",
            arguments = listOf(navArgument("nombre") { type = NavType.StringType })
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: "Operario"
            PantallaCatalogo(navController, stockViewModel, nombre)
        }

        // Pantalla 3 -> recibe el id del producto como argumento (Int)
        composable(
            route = "edicion/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            PantallaEdicion(navController, stockViewModel, id)
        }

        // Pantalla 4 -> reporte financiero
        composable("reporte") {
            PantallaReporte(navController, stockViewModel)
        }
    }
}
