package com.example.cafeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Estado elevado (State Hoisting)
            var contador by remember { mutableStateOf(0) }

            // Funciones para los botones
            fun incrementar() { contador++ }
            fun reiniciar() { contador = 0 }

            // UI
            PantallaCafe(
                contador = contador,
                onIncrementar = { incrementar() },
                onReiniciar = { reiniciar() }
            )
        }
    }
}

@Composable
fun PantallaCafe(
    contador: Int,
    onIncrementar: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "Cafetería",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Contador
        Text(
            text = "Tazas: $contador",
            fontSize = 40.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Mensaje condicional (lo que pide el ejercicio)
        if (contador > 10) {
            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red,
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botones
        Button(
            onClick = onIncrementar
        ) {
            Text("Añadir taza")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onReiniciar
        ) {
            Text("Reiniciar")
        }
    }
}