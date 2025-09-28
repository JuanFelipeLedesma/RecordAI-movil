package com.example.miappmovil.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.components.PrimaryButton
import com.example.miappmovil.ui.components.OutlineButton
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.ui.graphics.Color
import com.example.miappmovil.ui.theme.Emerald
import com.example.miappmovil.ui.theme.OutlinePill

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ConfirmacionTranscripcionScreen(
    onAceptar: () -> Unit,
    onEditar: () -> Unit,
    onCancelar: () -> Unit
) {
    var texto by remember { mutableStateOf("“El 25 de agosto a las 8 am es el cumple de Isabella Q. Recuérdame el día antes”") }
    var categoria by remember { mutableStateOf("🎂 Cumpleaños") }
    var fecha by remember { mutableStateOf("25/08/2024") }

    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Spacer(Modifier.height(8.dp))

        // Título fuerte (como en el mock)
        Text("¿Esto fue lo que dijiste?", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)

        // Burbuja del texto reconocido
        Surface(
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 0.dp,
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Text(
                texto,
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        Text("Selecciona el tipo de recordatorio", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

        // Chips en FlowRow (horizontal, sin “píldora vertical”)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf("🎂 Cumpleaños","🩺 Médico","🛒 Compras","🏠 Casa","🧩 Otro").forEach { label ->
                CategoryChipConfirm(
                    text = label,
                    selected = categoria == label,
                    onClick = { categoria = label }
                )
            }
        }

        Text("Selecciona la fecha", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        )

        PrimaryButton("Agregar al calendario", modifier = Modifier.fillMaxWidth(), onClick = onAceptar)


        // Botones inferiores del mismo tamaño
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(
                onClick = onEditar,
                modifier = Modifier.weight(1f).height(56.dp),
                shape = RoundedCornerShape(18.dp)
            ) { Text("Corregir") }

            OutlinedButton(
                onClick = onCancelar,
                modifier = Modifier.weight(1f).height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.6.dp, brush = SolidColor(MaterialTheme.colorScheme.error))
            ) { Text("Cancelar") }
        }
    }
}

@Composable
private fun CategoryChipConfirm(text: String, selected: Boolean, onClick: () -> Unit) {
    val border = if (selected) Emerald else OutlinePill
    val bg = if (selected) Emerald.copy(alpha = .10f) else Color.Transparent
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = bg,
        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.6.dp, brush = SolidColor(border))
    ) {
        Text(
            text,
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
            color = if (selected) Emerald else MaterialTheme.colorScheme.onSurface
        )
    }
}