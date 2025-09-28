package com.example.miappmovil.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.components.PrimaryButton
import com.example.miappmovil.ui.components.OutlineButton

@Composable
fun EditarRecordatorioScreen(onGuardar: () -> Unit) {
    var titulo by remember { mutableStateOf("Cumpleaños de Isabella Q.") }
    var fecha by remember { mutableStateOf("2025-08-25") }
    var hora by remember { mutableStateOf("08:00") }
    var notas by remember { mutableStateOf("Recordar comprar regalo") }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Editar recordatorio", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
        OutlinedTextField(value = titulo, onValueChange = { titulo = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Título") })
        OutlinedTextField(value = fecha, onValueChange = { fecha = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Fecha") })
        OutlinedTextField(value = hora, onValueChange = { hora = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Hora") })
        OutlinedTextField(value = notas, onValueChange = { notas = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Notas") })
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            OutlineButton("Cancelar", modifier = Modifier.weight(1f)) { /* back con sistema */ }
            PrimaryButton("Guardar", modifier = Modifier.weight(1f), onClick = onGuardar)
        }
    }
}