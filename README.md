# Práctica 15 - Notificaciones Locales y Push (FCM)

App Android con Jetpack Compose: notificaciones locales (NotificationChannel + PendingIntent)
y notificaciones push con Firebase Cloud Messaging (token, Data Payload y Deep Link).

## Configuración de Firebase
1. Crear un proyecto en https://console.firebase.google.com
2. Registrar una app Android con el paquete `com.example.practica15`
3. Descargar `google-services.json` y copiarlo en la carpeta `app/`
   (el archivo no está en el repositorio por seguridad)
4. Sincronizar Gradle y ejecutar la app
5. Copiar el token que aparece en pantalla y enviar una prueba desde Firebase > Mensajería

## Data Payload para el Deep Link
Claves personalizadas: `destino` (por ejemplo `promo`) y `mensaje_oculto`.
