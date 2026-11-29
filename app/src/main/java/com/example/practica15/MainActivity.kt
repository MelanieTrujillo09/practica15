package com.example.practica15

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    // Datos que llegan desde la notificación (PendingIntent o Deep Link de FCM)
    private var destino by mutableStateOf<String?>(null)
    private var mensaje by mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        leerIntent(intent)
        setContent {
            val destinoActual = destino
            if (destinoActual == null) {
                NotificacionScreen()
            } else {
                DestinoScreen(
                    destino = destinoActual,
                    mensaje = mensaje,
                    onVolver = { destino = null }
                )
            }
        }
    }

    // Se ejecuta cuando la app ya estaba abierta y llega una notificación
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        leerIntent(intent)
    }

    private fun leerIntent(intent: Intent?) {
        val extras = intent?.extras ?: return
        val destinoRecibido = extras.getString("destino") ?: return
        destino = destinoRecibido
        mensaje = extras.getString("mensaje") ?: extras.getString("mensaje_oculto") ?: ""
    }
}