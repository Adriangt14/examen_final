package com.example.examen_final

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PantallaHabitaciones(listaHabitaciones: List<Habitacion>) {
    val contexto = LocalContext.current
    val telefonoHotel = "50255551234"

    fun contactarHotel(nombreHabitacion: String) {
        Toast.makeText(contexto, "Contactando por $nombreHabitacion en Hotel Figueroa", Toast.LENGTH_SHORT).show()
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$telefonoHotel")
        }
        contexto.startActivity(intent)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFECEFF1)) // Mismo gris de inicio
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hotel Figueroa",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32) // Mismo verde de inicio
        )
        Text(
            text = "Habitaciones disponibles y precios",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(listaHabitaciones) { habitacion ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White) // Tarjetas blancas para contraste
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = habitacion.nombre,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32)
                            )
                            Text(
                                text = if (habitacion.disponible) "Disponible" else "Ocupada",
                                color = if (habitacion.disponible) Color(0xFF2E7D32) else Color.Red
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(text = habitacion.descripcion)
                        Text(text = "Capacidad: ${habitacion.capacidad} persona(s)")
                        Text(
                            text = "Precio por noche: Q${habitacion.precioPorNoche}",
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = { contactarHotel(habitacion.nombre) },
                            enabled = habitacion.disponible,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)) // Botón verde
                        ) {
                            Text(text = if (habitacion.disponible) "Contactar Hotel Figueroa" else "No disponible")
                        }
                    }
                }
            }
        }
    }
}