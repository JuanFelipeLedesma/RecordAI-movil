package com.example.miappmovil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.miappmovil.ui.screens.*
import com.example.miappmovil.ui.theme.MiAppMovilTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.outlined.DateRange

sealed class Screen(val title: String) {
    data object Login : Screen("Login")
    data object Registro : Screen("Registro")
    data object Onboarding : Screen("¡Bienvenido!")
    data object Grabar : Screen("Grabar")
    data object Calendario : Screen("Calendario")
    data object Ajustes : Screen("Ajustes")
    data object Confirmacion : Screen("Confirmación")
    data object Editar : Screen("Editar")
    data object Privacy : Screen("Privacidad")
    data object History : Screen("Historial")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppRoot() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot() {
    MiAppMovilTheme {
        val backStack = remember { mutableStateListOf<Screen>(Screen.Login) }
        fun navigate(s: Screen) { backStack.add(s) }
        fun back() { if (backStack.size > 1) backStack.removeAt(backStack.lastIndex) }
        val current = backStack.last()

        BackHandler { back() }

        val showBottomBar = current in listOf(Screen.Grabar, Screen.Calendario, Screen.Ajustes)

        Scaffold(
            topBar = {
                if (current !in listOf(Screen.Login)) {
                    CenterAlignedTopAppBar(
                        title = { Text(current.title) },
                        navigationIcon = {
                            if (backStack.size > 1 && current !in listOf(Screen.Grabar, Screen.Calendario, Screen.Ajustes)) {
                                IconButton(onClick = { back() }) { Icon(Icons.Outlined.ArrowBack, null) }
                            }
                        }
                    )
                }
            },
            bottomBar = {
                if (current in listOf(Screen.Grabar, Screen.Calendario, Screen.Ajustes)) {
                    NavigationBar(
                        containerColor = Color.White
                    ) {
                        NavigationBarItem(
                            selected = current == Screen.Grabar,
                            onClick = { if (current != Screen.Grabar) navigate(Screen.Grabar) },
                            icon = { Icon(Icons.Outlined.Mic, null) },
                            label = { Text("Grabar") },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary
                            )
                        )
                        NavigationBarItem(
                            selected = current == Screen.Calendario,
                            onClick = { if (current != Screen.Calendario) navigate(Screen.Calendario) },
                            icon = { Icon(Icons.Outlined.DateRange, null) },
                            label = { Text("Calendario") },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary
                            )
                        )
                        NavigationBarItem(
                            selected = current == Screen.Ajustes,
                            onClick = { if (current != Screen.Ajustes) navigate(Screen.Ajustes) },
                            icon = { Icon(Icons.Outlined.Settings, null) },
                            label = { Text("Ajustes") },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                }
            }
        )
        { inner ->
            Box(Modifier.padding(inner)) {
                when (current) {
                    Screen.Login -> LoginScreen(
                        onLogin = { navigate(Screen.Onboarding) },
                        onGoToRegister = { navigate(Screen.Registro) }
                    )
                    Screen.Registro -> RegistroScreen(onRegisterDone = { navigate(Screen.Onboarding) })
                    Screen.Onboarding -> OnboardingScreen(onContinue = { navigate(Screen.Calendario) })
                    Screen.Grabar -> GrabarRecordatorioScreen(onConfirmar = { navigate(Screen.Confirmacion) })
                    Screen.Calendario -> HomeCalendarioScreen(
                        onGoNuevo = { navigate(Screen.Grabar) },
                        onGoHistory = { navigate(Screen.History) },
                        onGoEditar = { navigate(Screen.Editar) }
                    )
                    Screen.Ajustes -> AjustesScreen(
                        onVerPrivacidad = { navigate(Screen.Privacy) },
                        onVerHistorial = { navigate(Screen.History) }
                    )
                    Screen.Confirmacion -> ConfirmacionTranscripcionScreen(
                        onAceptar = { navigate(Screen.Calendario) },
                        onEditar = { navigate(Screen.Editar) },
                        onCancelar = { navigate(Screen.Grabar) }
                    )
                    Screen.Editar -> EditarRecordatorioScreen(onGuardar = { navigate(Screen.Calendario) })
                    Screen.Privacy -> PrivacyScreen()
                    Screen.History -> HistoryScreen()
                }
            }
        }
    }
}