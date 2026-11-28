/*
 * Smart Island (2026)
 * © Animesh Gupta — github.com/agupta07505
 * Licensed under the GNU GPL v3 License
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 */

package com.agupta07505.smartisland.model

/**
 * Every activity the island can show, each with its own switch. `id` is persisted in
 * SmartIslandSettings.disabledEvents; `label` is the long description (Demo tab), `shortLabel` fits a Home tile.
 */
enum class IslandEvent(val id: String, val label: String, val shortLabel: String, val group: String) {
    PLUGGED_IN("battery_plugged_in", "Cargador conectado (tarjeta breve)", "Conectado", "Power"),
    PLUGGED_OUT("battery_plugged_out", "Cargador desconectado", "Desconectado", "Power"),
    FULLY_CHARGED("battery_full", "Carga completa", "Completa", "Power"),
    LOW_BATTERY("battery_low", "Batería baja", "Batería baja", "Power"),
    BATTERY_SAVER("battery_saver", "Ahorro de batería", "Ahorro", "Power"),

    WIFI("wifi", "Wi-Fi conectado (muestra el nombre de la red)", "Wi-Fi", "Connectivity"),
    VPN("vpn", "VPN conectada (muestra ubicación)", "VPN", "Connectivity"),
    WIFI_DISCONNECTED("wifi_disconnected", "Wi-Fi desconectado", "Sin Wi-Fi", "Connectivity"),
    VPN_DISCONNECTED("vpn_disconnected", "VPN desconectada (tráfico sin protección)", "Sin VPN", "Connectivity"),
    BLUETOOTH("bluetooth", "Bluetooth conectado", "Bluetooth", "Connectivity"),
    USB_CONNECTED("usb_connected", "Dispositivo USB conectado", "USB conectado", "Connectivity"),
    USB_DISCONNECTED("usb_disconnected", "Dispositivo USB desconectado", "USB desconectado", "Connectivity"),
    HEADPHONES_CONNECTED("headphones_connected", "Auriculares con cable conectados", "Auriculares conectados", "Connectivity"),
    HEADPHONES_DISCONNECTED("headphones_disconnected", "Auriculares con cable desconectados", "Auriculares desconectados", "Connectivity"),
    HOTSPOT("hotspot", "Zona Wi-Fi", "Zona Wi-Fi", "Connectivity"),

    CALL("call", "Llamadas entrantes y activas", "Llamadas", "Activities"),
    MUSIC("music", "Reproductor de música", "Música", "Activities"),
    NOTIFICATION("notification", "Notificaciones de aplicaciones", "Notificaciones", "Activities"),
    NAVIGATION("navigation", "Navegación", "Navegación", "Activities"),
    LIVE_ACTIVITY("live_activity", "Actividades en directo", "En directo", "Activities"),
    DOWNLOAD("download", "Descargas", "Descargas", "Activities"),
    UPLOAD("upload", "Subidas", "Subidas", "Activities"),
    BACKUP("backup", "Copias de seguridad y restauración", "Copias", "Activities"),
    FILE_COPY_MOVE("file_copy_move", "Copiar y mover archivos", "Copiar / mover", "Activities"),
    FILE_DELETE("file_delete", "Borrado de archivos", "Borrar", "Activities"),
    APP_INSTALL("app_install", "Instalación y actualización de aplicaciones", "Instalaciones", "Activities"),
    FLASHLIGHT("flashlight", "Linterna", "Linterna", "Activities"),
    SCREEN_RECORDING("screen_recording", "Grabación de pantalla", "Grabar pantalla", "Activities"),
    AUDIO_RECORDING("audio_recording", "Grabación de audio", "Grabar audio", "Activities"),
    TIMER("timer", "Temporizador", "Temporizador", "Activities"),
    STOPWATCH("stopwatch", "Cronómetro", "Cronómetro", "Activities"),
    // drawn by ui/FaceIdLayer.kt over the cutout, not as a card
    FACE_UNLOCK("face_unlock", "Animación de desbloqueo facial", "Desbloqueo facial", "Activities");

    /**
     * True when the event has its own auto-expand switch on the Home tab. Calls always open the island, so they have
     * none.
     */
    val canSwitchAutoExpand: Boolean get() = this != CALL && this != FACE_UNLOCK

    /**
     * True when the event has its own "hide on the lock screen" switch. Calls never do: a ringing call must stay
     * reachable.
     */
    val canHideOnLockScreen: Boolean get() = this != CALL && this != FACE_UNLOCK

    companion object {
        /** Event for real app notifications (not system broadcasts). */
        fun forListenerMode(mode: IslandMode, transferKind: TransferKind = TransferKind.DOWNLOAD): IslandEvent? = when (mode) {
            IslandMode.Notification -> NOTIFICATION
            IslandMode.IncomingCall -> CALL
            IslandMode.Music -> MUSIC
            IslandMode.LiveActivity -> LIVE_ACTIVITY
            IslandMode.Navigation -> NAVIGATION
            IslandMode.DownloadUpload -> forTransfer(transferKind)
            IslandMode.Hotspot -> HOTSPOT
            IslandMode.ScreenRecording -> SCREEN_RECORDING
            IslandMode.AudioRecording -> AUDIO_RECORDING
            IslandMode.Timer -> TIMER
            IslandMode.Stopwatch -> STOPWATCH
            else -> null
        }

        fun forTransfer(kind: TransferKind): IslandEvent = when (kind) {
            TransferKind.DOWNLOAD -> DOWNLOAD
            TransferKind.UPLOAD -> UPLOAD
            TransferKind.BACKUP -> BACKUP
            TransferKind.COPY_MOVE -> FILE_COPY_MOVE
            TransferKind.DELETE -> FILE_DELETE
            TransferKind.INSTALL -> APP_INSTALL
        }

        /**
         * Event a posted island notification belongs to, for filtering against the user's switches; null for modes
         * that are never gated (Empty).
         */
        fun forNotification(n: IslandNotification): IslandEvent? = when (n.mode) {
            IslandMode.Empty -> null
            IslandMode.Notification -> NOTIFICATION
            IslandMode.IncomingCall -> CALL
            IslandMode.Music -> MUSIC
            IslandMode.Battery -> when (n.category) {
                "battery_plugged_in" -> PLUGGED_IN
                "battery_plugged_out" -> PLUGGED_OUT
                "battery_full" -> FULLY_CHARGED
                "battery_saver" -> BATTERY_SAVER
                "battery_low" -> LOW_BATTERY
                else -> PLUGGED_IN
            }
            IslandMode.LiveActivity -> LIVE_ACTIVITY
            IslandMode.Navigation -> NAVIGATION
            IslandMode.DownloadUpload ->
                if (n.transferKind == TransferKind.DOWNLOAD && n.key.contains("upload", ignoreCase = true)) {
                    UPLOAD
                } else {
                    forTransfer(n.transferKind)
                }
            IslandMode.Hotspot -> HOTSPOT
            IslandMode.Bluetooth -> when (n.category) {
                "wifi" -> WIFI
                "vpn" -> VPN
                "wifi_disconnected" -> WIFI_DISCONNECTED
                "vpn_disconnected" -> VPN_DISCONNECTED
                "usb_connected" -> USB_CONNECTED
                "usb_disconnected" -> USB_DISCONNECTED
                "headphones_connected" -> HEADPHONES_CONNECTED
                "headphones_disconnected" -> HEADPHONES_DISCONNECTED
                else -> BLUETOOTH
            }
            IslandMode.Flashlight -> FLASHLIGHT
            IslandMode.ScreenRecording -> SCREEN_RECORDING
            IslandMode.AudioRecording -> AUDIO_RECORDING
            IslandMode.Timer -> TIMER
            IslandMode.Stopwatch -> STOPWATCH
        }
    }
}
