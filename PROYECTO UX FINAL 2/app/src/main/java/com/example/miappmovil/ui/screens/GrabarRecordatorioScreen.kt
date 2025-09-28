package com.example.miappmovil.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.theme.Emerald
import kotlinx.coroutines.delay

@Composable
fun GrabarRecordatorioScreen(onConfirmar: () -> Unit) {
    var recording by remember { mutableStateOf(false) }
    var seconds by remember { mutableStateOf(0) }

    LaunchedEffect(recording) {
        while (recording) { delay(1000); seconds += 1 }
        if (!recording && seconds > 0) {
            // Al detener, vamos directo a Confirmación (como en el flujo)
            onConfirmar()
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            String.format("%02d:%02d", seconds/60, seconds%60),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        // Área “onda”
        Box(
            Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(MaterialTheme.shapes.large)
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) { Text(if (recording) "〰️〰️〰️〰️〰️" else "────────────") }

        // ÚNICO botón: mic grande (verde → rojo)
        Box(
            Modifier
                .size(112.dp)
                .clip(CircleShape)
                .background(if (recording) MaterialTheme.colorScheme.error else Emerald)
                .clickable {
                    if (recording) {
                        recording = false
                    } else {
                        seconds = 0
                        recording = true
                    }
                },
            contentAlignment = Alignment.Center
        ) { Text("🎙️") } // si ya cambiaste a ícono Material, puedes poner Icon(Icons.Outlined.Mic, null, tint = Color.White)

        Text(
            if (recording) "Grabando… toca para detener" else "Toca para grabar / vuelve a tocar para detener",
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = .8f)
        )
    }
}