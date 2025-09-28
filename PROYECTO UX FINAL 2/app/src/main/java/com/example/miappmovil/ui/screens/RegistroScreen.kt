package com.example.miappmovil.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.components.FilledField
import com.example.miappmovil.ui.components.PrimaryButton

@Composable
fun RegistroScreen(onRegisterDone: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var acepta by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(Modifier.height(8.dp))

        // Quitamos el “Registro” del cuerpo; solo labels del formulario
        Text("Nombre", fontWeight = FontWeight.SemiBold)
        FilledField(value = nombre, onValueChange = { nombre = it }, placeholder = "Tu nombre", modifier = Modifier.fillMaxWidth())

        Text("Apellido", fontWeight = FontWeight.SemiBold)
        FilledField(value = apellido, onValueChange = { apellido = it }, placeholder = "Tu apellido", modifier = Modifier.fillMaxWidth())

        Text("Correo", fontWeight = FontWeight.SemiBold)
        FilledField(value = correo, onValueChange = { correo = it }, placeholder = "tu@email.com", modifier = Modifier.fillMaxWidth())

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = acepta, onCheckedChange = { acepta = it })
            Spacer(Modifier.width(8.dp))
            Text(
                "Yo, autorizo el procesamiento de mis datos personales de acuerdo con la política de privacidad.",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = .85f)
            )
        }

        PrimaryButton(
            text = "Registrarme",
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            onClick = onRegisterDone
        )

        Spacer(Modifier.height(12.dp))
        Text("🎙️  Recordatorios por voz", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .55f))
        Spacer(Modifier.height(8.dp))
    }
}