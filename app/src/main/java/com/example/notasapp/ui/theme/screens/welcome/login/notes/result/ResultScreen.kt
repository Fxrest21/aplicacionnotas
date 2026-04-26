// Archivo: ui/screens/result/ResultScreen.kt
package com.example.notasapp.ui.screens.result

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ResultScreen(
    navController: NavController, // -> Recibe el NavController
    avg: Double
) {
    val passed = avg >= 6.0
    val resultColor = if (passed) Color(0xFF4CAF50) else MaterialTheme.colorScheme.error

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Resultado Final", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "Tu promedio es: %.2f".format(avg),
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            if (passed) "¡Aprobado!" else "Reprobado",
            style = MaterialTheme.typography.titleLarge,
            color = resultColor
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {
                // -> Usa el NavController para volver a la pantalla de notas
                navController.navigate("notes") {
                    popUpTo("notes") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular de Nuevo")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                // -> Usa el NavController para volver al login, limpiando la pila de pantallas
                navController.navigate("login") {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar Sesión")
        }
    }
}