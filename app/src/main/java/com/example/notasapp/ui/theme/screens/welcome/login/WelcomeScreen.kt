// Archivo: ui/screens/welcome/WelcomeScreen.kt
package com.example.notasapp.ui.screens.welcome

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun WelcomeScreen(
    navController: NavController, // -> Recibe el NavController
    name: String                  // -> Recibe el nombre del usuario
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hola, $name",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { navController.navigate("notes") }, // -> Usa el NavController para navegar
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular mis Notas")
        }
    }
}