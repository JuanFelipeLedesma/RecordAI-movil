package com.example.miappmovil.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class HistoryItem(val date: String, val title: String, val badge: String, val time: String)

@Composable
fun HistoryScreen() {
    var filtro by remember { mutableStateOf("Todos") }

    // Muchos tipos para que el row horizontal tenga scroll
    val filtros = listOf(
        "Todos", "🎂 Cumpleaños", "🩺 Médico", "🛒 Compras", "🏠 Casa", "🧩 Otro",
        "📚 Estudio", "💼 Trabajo", "✈️ Viaje"
    )

    val items = remember {
        listOf(
            HistoryItem("24 Ago 2025", "Cumpleaños de Isabella Q.", "🎂 Cumpleaños", "08:00"),
            HistoryItem("12 Ago 2025", "Cita médica", "🩺 Médico", "15:00"),
            HistoryItem("05 Ago 2025", "Pago servicios de casa", "🏠 Casa", "09:00"),
            HistoryItem("01 Ago 2025", "Comprar regalo", "🛒 Compras", "18:30")
        )
    }

    val toShow = items.filter { filtro == "Todos" || it.badge == filtro }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Historial", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)

        // Filtros en LazyRow (scroll horizontal)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(filtros) { tag ->
                val selected = filtro == tag
                FilterChip(
                    selected = selected,
                    onClick = { filtro = tag },
                    label = { Text(tag) }
                )
            }
        }

        // Lista SIN espacio superior extra (solo bottom padding)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(toShow) { it ->
                ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(it.date, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f))
                        Text(it.title, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            AssistChip(onClick = {}, label = { Text(it.badge) })
                            AssistChip(onClick = {}, label = { Text(it.time) })
                        }
                    }
                }
            }
        }
    }
}