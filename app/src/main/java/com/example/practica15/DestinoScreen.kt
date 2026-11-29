package com.example.practica15

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DestinoScreen(destino: String, mensaje: String, onVolver: () -> Unit) {
    val origen = if (destino == "local") {
        "Notificación local (PendingIntent)"
    } else {
        "Notificación push (Deep Link)"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pantalla de destino") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("¡Llegaste desde una notificación!", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Origen: $origen")
            Text("Destino recibido: $destino")
            Text("Mensaje: $mensaje")
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onVolver) { Text("Volver al inicio") }
        }
    }
}