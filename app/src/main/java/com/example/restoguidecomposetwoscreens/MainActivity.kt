package com.example.restoguidecomposetwoscreens
import com.example.restoguidecomposetwoscreens.ui.theme.RestoGuideComposeTwoScreensTheme

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.ui.tooling.preview.Preview
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
                RestoGuideComposeTwoScreensTheme { // usa el tema que trae la plantilla (Material 3)
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNav()
                }
            }
        }
    }
}

// ---------- Navegación ----------
@Composable
fun AppNav() {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = "screen1"
    ) {
        composable("screen1") {
            ScreenOne(
                onSend = { text ->
                    val encoded = Uri.encode(text)
                    nav.navigate("screen2/$encoded")
                }
            )
        }
        composable(
            route = "screen2/{message}",
            arguments = listOf(
                navArgument("message") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val message = backStackEntry.arguments?.getString("message").orEmpty()
            ScreenTwo(
                message = message,
                onBack = { nav.popBackStack() }
            )
        }
    }
}

// ---------- Pantalla 1 (tema restaurantes) ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenOne(
    onSend: (String) -> Unit
) {
    var name by rememberSaveable { mutableStateOf("Sabor Andino") } // valor por defecto

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Guía de restaurantes",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(8.dp))
        Text(
            text = "Ingresa el nombre del restaurante y abre el detalle.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre del restaurante") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { onSend(name.ifBlank { "Restaurante sin nombre" }) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver detalle")
        }
    }
}


// ---------- Pantalla 2 (muestra el texto recibido) ----------
@Composable
fun ScreenTwo(
    message: String,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Detalle del restaurante",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        Surface(
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = message,
                    style = MaterialTheme.typography.titleMedium
                )
                // Texto extra simulando campos del detalle (opcional, solo decorativo)
                Spacer(Modifier.height(8.dp))
                Text("Cocina: Peruana · Zona: Centro · Precio: $$")
                Text("Horario: 12:00–23:00")
            }
        }

        Spacer(Modifier.height(16.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.align(Alignment.Start)
        ) {
            Text("Regresar")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewScreenOne() {
    RestoGuideComposeTwoScreensTheme {
        ScreenOne(onSend = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScreenTwo() {
    RestoGuideComposeTwoScreensTheme {
        ScreenTwo(message = "Sabor Andino", onBack = {})
    }
}



