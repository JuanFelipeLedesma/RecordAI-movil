package com.example.miappmovil.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miappmovil.ui.components.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.miappmovil.R

@Composable
fun LoginScreen(onLogin: () -> Unit, onGoToRegister: () -> Unit) {
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    val scroll = rememberScrollState()

    Column(
        Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()                 // evita que el teclado tape los campos
            .verticalScroll(scroll)
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(36.dp))
        BrandBadge()
        Text("RECORD AI", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
        Text("Bienvenido de nuevo", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))

        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth()) { Text("Usuario", fontWeight = FontWeight.SemiBold) }
        FilledField(value = user, onValueChange = { user = it }, placeholder = "Ingresa tu usuario", modifier = Modifier.fillMaxWidth())

        Row(Modifier.fillMaxWidth()) { Text("Contraseña", fontWeight = FontWeight.SemiBold) }
        FilledField(value = pass, onValueChange = { pass = it }, placeholder = "Ingresa tu contraseña", modifier = Modifier.fillMaxWidth())

        Button(
            onClick = onLogin,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = MaterialTheme.shapes.large,
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
        ) { Text("Ingresar", fontWeight = FontWeight.SemiBold) }

        OutlineButton("Registrarse", modifier = Modifier.fillMaxWidth(), onClick = onGoToRegister)

        LabeledDivider("o continuar con", modifier = Modifier.padding(top = 6.dp, bottom = 6.dp))

        // Botones sociales con iconos reales (se agregan en el paso 3)
        SocialButton("Google", iconRes = R.drawable.ic_logo_google, modifier = Modifier.fillMaxWidth()) { }
        SocialButton("Facebook", iconRes = R.drawable.ic_logo_facebook, modifier = Modifier.fillMaxWidth()) { }

        Spacer(Modifier.height(24.dp)) // margen extra al final para pantallas pequeñas
    }
}