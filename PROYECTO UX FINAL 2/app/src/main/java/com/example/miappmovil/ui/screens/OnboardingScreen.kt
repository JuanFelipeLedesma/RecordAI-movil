package com.example.miappmovil.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.components.NumberBadge
import com.example.miappmovil.ui.components.PrimaryButton

@Composable
fun OnboardingScreen(onContinue: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .padding(top = 168.dp)
    ) {
        // Contenido arriba
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                "Así funciona Record AI",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f)
            )

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StepItem(
                    num = 1,
                    title = "Graba el recordatorio",
                    subtitle = "Presiona y habla",
                    modifier = Modifier.weight(1f)
                )
                StepItem(
                    num = 2,
                    title = "Revisa la transcripción",
                    subtitle = "Confirma el texto",
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StepItem(
                    num = 3,
                    title = "Personaliza",
                    subtitle = "Ajusta detalles",
                    modifier = Modifier.weight(1f)
                )
                StepItem(
                    num = 4,
                    title = "Ábrelo en el calendario",
                    subtitle = "Guarda el evento",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Botón fijo abajo
        PrimaryButton(
            text = "Continuar",
            onClick = onContinue,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
private fun StepItem(
    num: Int,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.Start
    ) {
        NumberBadge(num)
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Text(subtitle, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f))
    }
}