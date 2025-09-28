package com.example.miappmovil.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AjustesScreen(
    onVerPrivacidad: () -> Unit,
    onVerHistorial: () -> Unit,
    email: String = "lede@uni.edu.co" // ejemplo
) {
    var notis by remember { mutableStateOf(true) }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Ajustes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)

        ElevatedCard {
            Column(Modifier.fillMaxWidth()) {
                ListItem(
                    headlineContent = { Text("Notificaciones") },
                    supportingContent = {
                        Text(if (notis) "Notificaciones activadas" else "Notificaciones desactivadas", color = MaterialTheme.colorScheme.primary)
                    },
                    leadingContent = { Icon(Icons.Outlined.Notifications, contentDescription = null) },
                    trailingContent = { Switch(checked = notis, onCheckedChange = { notis = it }) }
                )
                Divider()

                // Correo con el email visible
                ListItem(
                    headlineContent = { Text("Correo electrónico") },
                    supportingContent = { Text(email) },
                    leadingContent = { Icon(Icons.Outlined.Email, contentDescription = null) }
                )
                Divider()

                ListItem(
                    headlineContent = { Text("Privacidad") },
                    leadingContent = { Icon(Icons.Outlined.Lock, contentDescription = null) },
                    modifier = Modifier.clickable { onVerPrivacidad() }
                )
                Divider()

                // Acerca de: texto útil
                ListItem(
                    headlineContent = { Text("Acerca de") },
                    supportingContent = {
                        Text("Record AI v1.0 • Proyecto académico – App para crear recordatorios por voz, confirmar la transcripción y guardarlos en calendario.")
                    },
                    leadingContent = { Icon(Icons.Outlined.Info, contentDescription = null) }
                )
                Divider()

                ListItem(
                    headlineContent = { Text("Historial") },
                    leadingContent = { Icon(Icons.Outlined.ReceiptLong, contentDescription = null) },
                    modifier = Modifier.clickable { onVerHistorial() }
                )
            }
        }
    }
}