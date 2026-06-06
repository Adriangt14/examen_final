package com.example.examen_final

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AplicacionPrincipal()
            }
        }
    }
}

@Composable
fun AplicacionPrincipal() {
    val listaHabitaciones = remember {
        listOf(
            Habitacion("Habitación Individual", "Cama individual, WiFi, baño privado y desayuno incluido.", 45.00, 1, true),
            Habitacion("Habitación Doble", "Dos camas, aire acondicionado, TV y vista al jardín.", 70.00, 2, true),
            Habitacion("Suite Familiar", "Dos dormitorios, sala pequeña, minibar y balcón privado.", 125.00, 4, false)
        )
    }

    var pantallaActual by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") },
                    selected = pantallaActual == 0,
                    onClick = { pantallaActual = 0 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.List, contentDescription = "Habitaciones") },
                    label = { Text("Habitaciones") },
                    selected = pantallaActual == 1,
                    onClick = { pantallaActual = 1 }
                )
            }
        }
    ) { espacioInterior ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(espacioInterior),
            color = MaterialTheme.colorScheme.background
        ) {
            when (pantallaActual) {
                0 -> PantallaInicio()
                1 -> PantallaHabitaciones(listaHabitaciones = listaHabitaciones)
            }
        }
    }
}