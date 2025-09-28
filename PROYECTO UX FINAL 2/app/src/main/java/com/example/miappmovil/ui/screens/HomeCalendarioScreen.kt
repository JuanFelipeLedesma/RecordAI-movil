package com.example.miappmovil.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.theme.Emerald
import com.example.miappmovil.ui.theme.OutlinePill
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow

data class Reminder(val title: String, val time: String, val tag: String)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeCalendarioScreen(
    onGoNuevo: () -> Unit,
    onGoHistory: () -> Unit,
    onGoEditar: () -> Unit
) {
    val scroll = rememberScrollState()

    var selectedDay by remember { mutableStateOf(24) }
    var categoria by remember { mutableStateOf("🎂 Cumpleaños") }

    // Data de ejemplo
    val remindersByDay = remember {
        mapOf(
            24 to listOf(
                Reminder("Cumpleaños de Isabella Q.", "08:00", "🎂 Cumpleaños"),
                Reminder("Comprar regalo", "18:30", "🛒 Compras")
            ),
            12 to listOf(Reminder("Cita médica", "15:00", "🩺 Médico")),
            5  to listOf(Reminder("Pago de servicios", "09:00", "🏠 Casa"))
        )
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header mes
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) { Icon(Icons.Outlined.ChevronLeft, null) }
            Text("Agosto 2025", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
            IconButton(onClick = {}) { Icon(Icons.Outlined.ChevronRight, null) }
        }

        // Calendario “card”
        Card(shape = RoundedCornerShape(18.dp)) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    listOf("L","M","X","J","V","S","D").forEach {
                        Text(it, modifier = Modifier.weight(1f), textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold)
                    }
                }
                val dias = (1..31).toList()
                for (row in 0 until 5) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        for (col in 0..6) {
                            val index = row * 7 + col
                            val txt = dias.getOrNull(index)?.toString() ?: ""
                            val day = dias.getOrNull(index)
                            val selected = day == selectedDay
                            Surface(
                                onClick = { if (day != null) selectedDay = day },
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(4.dp),
                                color = if (selected) Color.Black else Color.Transparent,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(txt, color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Chips categorías (en 2-3 filas, con estilo)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf("🎂 Cumpleaños","🩺 Médico","🛒 Compras","🏠 Casa","🧩 Otro").forEach { label ->
                val selected = categoria == label
                val border = if (selected) Emerald else OutlinePill
                val bg = if (selected) Emerald.copy(alpha = .10f) else Color.Transparent
                Surface(
                    onClick = { categoria = label },
                    shape = RoundedCornerShape(50),
                    color = bg,
                    border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.6.dp, brush = SolidColor(border))
                ) {
                    Text(
                        label,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                        color = if (selected) Emerald else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // Lista de recordatorios del día (si hay)
        val todays = remindersByDay[selectedDay].orEmpty()
        if (todays.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Recordatorios del día $selectedDay", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                todays.forEach { r ->
                    ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AssistChip(onClick = {}, label = { Text(r.time) })
                            Column(Modifier.weight(1f)) {
                                Text(r.title, fontWeight = FontWeight.SemiBold)
                                Text(r.tag, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f))
                            }
                            Text("Editar", color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }

        // CTA “¿Tienes algo que recordar?” + botón
        Card(shape = RoundedCornerShape(18.dp)) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("¿Tienes algo que recordar?", style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                Button(
                    onClick = onGoNuevo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(18.dp)
                ) { Text("Nuevo recordatorio", fontWeight = FontWeight.SemiBold) }
            }
        }

        Spacer(Modifier.height(12.dp)) // pequeño margen al final para respirar
    }
}