/*
 * Smart Island (2026)
 * © Animesh Gupta — github.com/agupta07505
 * Licensed under the GNU GPL v3 License
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 */

package com.agupta07505.smartisland.model

import com.agupta07505.smartisland.R
import com.agupta07505.smartisland.util.uiText

/**
 * Every activity the island can show, each with its own switch. `id` is persisted in
 * SmartIslandSettings.disabledEvents; `label` is the long description (Demo tab), `shortLabel` fits a Home tile.
 */
enum class IslandEvent(val id: String, private val englishLabel: String, private val englishShortLabel: String, val group: String) {
    PLUGGED_IN("battery_plugged_in", "Charger plugged in (brief card)", "Plugged in", "Power"),
    PLUGGED_OUT("battery_plugged_out", "Charger unplugged", "Unplugged", "Power"),
    FULLY_CHARGED("battery_full", "Fully charged", "Full", "Power"),
    LOW_BATTERY("battery_low", "Low battery", "Low battery", "Power"),
    BATTERY_SAVER("battery_saver", "Battery saver", "Saver", "Power"),

    WIFI("wifi", "Wi-Fi connected (shows network name)", "Wi-Fi", "Connectivity"),
    VPN("vpn", "VPN connected (shows location)", "VPN", "Connectivity"),
    WIFI_DISCONNECTED("wifi_disconnected", "Wi-Fi disconnected", "Wi-Fi lost", "Connectivity"),
    VPN_DISCONNECTED("vpn_disconnected", "VPN disconnected (traffic no longer protected)", "VPN lost", "Connectivity"),
    BLUETOOTH("bluetooth", "Bluetooth connected", "Bluetooth", "Connectivity"),
    USB_CONNECTED("usb_connected", "USB device plugged in", "USB in", "Connectivity"),
    USB_DISCONNECTED("usb_disconnected", "USB device unplugged", "USB out", "Connectivity"),
    HEADPHONES_CONNECTED("headphones_connected", "Wired Headphone plugged in", "Headphone in", "Connectivity"),
    HEADPHONES_DISCONNECTED("headphones_disconnected", "Wired Headphone unplugged", "Headphone out", "Connectivity"),
    HOTSPOT("hotspot", "Hotspot", "Hotspot", "Connectivity"),

    CALL("call", "Incoming and ongoing calls", "Calls", "Activities"),
    MUSIC("music", "Music player", "Music", "Activities"),
    NOTIFICATION("notification", "App notifications", "Notifications", "Activities"),
    NAVIGATION("navigation", "Navigation", "Navigation", "Activities"),
    LIVE_ACTIVITY("live_activity", "Live activities", "Live", "Activities"),
    DOWNLOAD("download", "Downloads", "Downloads", "Activities"),
    UPLOAD("upload", "Uploads", "Uploads", "Activities"),
    BACKUP("backup", "Backups and restores", "Backups", "Activities"),
    FILE_COPY_MOVE("file_copy_move", "File copy and move", "Copy / move", "Activities"),
    FILE_DELETE("file_delete", "File deletion", "Delete", "Activities"),
    APP_INSTALL("app_install", "App installs and updates", "Installs", "Activities"),
    FLASHLIGHT("flashlight", "Flashlight", "Flashlight", "Activities"),
    SCREEN_RECORDING("screen_recording", "Screen recording", "Screen rec.", "Activities"),
    AUDIO_RECORDING("audio_recording", "Audio recording", "Audio rec.", "Activities"),
    TIMER("timer", "Timer", "Timer", "Activities"),
    STOPWATCH("stopwatch", "Stopwatch", "Stopwatch", "Activities"),
    // drawn by ui/FaceIdLayer.kt over the cutout, not as a card
    FACE_UNLOCK("face_unlock", "Face ID scan (face unlock animation)", "Face ID", "Activities");

    val label: String get() = when (this) {
        PLUGGED_IN -> uiText(R.string.ui_bilingual_a_1, "Charger plugged in (brief card)")
        PLUGGED_OUT -> uiText(R.string.ui_bilingual_a_2, "Charger unplugged")
        FULLY_CHARGED -> uiText(R.string.ui_bilingual_a_3, "Fully charged")
        LOW_BATTERY -> uiText(R.string.ui_bilingual_a_4, "Low battery")
        BATTERY_SAVER -> uiText(R.string.ui_bilingual_a_5, "Battery saver")
        WIFI -> uiText(R.string.ui_bilingual_a_6, "Wi-Fi connected (shows network name)")
        VPN -> uiText(R.string.ui_bilingual_a_7, "VPN connected (shows location)")
        WIFI_DISCONNECTED -> uiText(R.string.ui_bilingual_a_8, "Wi-Fi disconnected")
        VPN_DISCONNECTED -> uiText(R.string.ui_bilingual_a_9, "VPN disconnected (traffic no longer protected)")
        BLUETOOTH -> uiText(R.string.ui_bilingual_a_10, "Bluetooth connected")
        USB_CONNECTED -> uiText(R.string.ui_bilingual_a_11, "USB device plugged in")
        USB_DISCONNECTED -> uiText(R.string.ui_bilingual_a_12, "USB device unplugged")
        HEADPHONES_CONNECTED -> uiText(R.string.ui_bilingual_a_13, "Wired Headphone plugged in")
        HEADPHONES_DISCONNECTED -> uiText(R.string.ui_bilingual_a_14, "Wired Headphone unplugged")
        HOTSPOT -> uiText(R.string.ui_bilingual_a_15, "Hotspot")
        CALL -> uiText(R.string.ui_bilingual_a_16, "Incoming and ongoing calls")
        MUSIC -> uiText(R.string.ui_bilingual_a_17, "Music player")
        NOTIFICATION -> uiText(R.string.ui_bilingual_a_18, "App notifications")
        NAVIGATION -> uiText(R.string.ui_bilingual_a_19, "Navigation")
        LIVE_ACTIVITY -> uiText(R.string.ui_bilingual_a_20, "Live activities")
        DOWNLOAD -> uiText(R.string.ui_bilingual_a_21, "Downloads")
        UPLOAD -> uiText(R.string.ui_bilingual_a_22, "Uploads")
        BACKUP -> uiText(R.string.ui_bilingual_a_23, "Backups and restores")
        FILE_COPY_MOVE -> uiText(R.string.ui_bilingual_a_24, "File copy and move")
        FILE_DELETE -> uiText(R.string.ui_bilingual_a_25, "File deletion")
        APP_INSTALL -> uiText(R.string.ui_bilingual_a_26, "App installs and updates")
        FLASHLIGHT -> uiText(R.string.ui_bilingual_a_27, "Flashlight")
        SCREEN_RECORDING -> uiText(R.string.ui_bilingual_a_28, "Screen recording")
        AUDIO_RECORDING -> uiText(R.string.ui_bilingual_a_29, "Audio recording")
        TIMER -> uiText(R.string.ui_bilingual_a_30, "Timer")
        STOPWATCH -> uiText(R.string.ui_bilingual_a_31, "Stopwatch")
        FACE_UNLOCK -> uiText(R.string.ui_bilingual_a_32, "Face ID scan (face unlock animation)")
    }

    val shortLabel: String get() = when (this) {
        PLUGGED_IN -> uiText(R.string.ui_bilingual_a_33, "Plugged in")
        PLUGGED_OUT -> uiText(R.string.ui_bilingual_a_34, "Unplugged")
        FULLY_CHARGED -> uiText(R.string.ui_bilingual_a_35, "Full")
        LOW_BATTERY -> uiText(R.string.ui_bilingual_a_4, "Low battery")
        BATTERY_SAVER -> uiText(R.string.ui_bilingual_a_36, "Saver")
        WIFI -> uiText(R.string.ui_bilingual_a_37, "Wi-Fi")
        VPN -> uiText(R.string.ui_bilingual_a_38, "VPN")
        WIFI_DISCONNECTED -> uiText(R.string.ui_bilingual_a_39, "Wi-Fi lost")
        VPN_DISCONNECTED -> uiText(R.string.ui_bilingual_a_40, "VPN lost")
        BLUETOOTH -> uiText(R.string.ui_bilingual_a_41, "Bluetooth")
        USB_CONNECTED -> uiText(R.string.ui_bilingual_a_42, "USB in")
        USB_DISCONNECTED -> uiText(R.string.ui_bilingual_a_43, "USB out")
        HEADPHONES_CONNECTED -> uiText(R.string.ui_bilingual_a_44, "Headphone in")
        HEADPHONES_DISCONNECTED -> uiText(R.string.ui_bilingual_a_45, "Headphone out")
        HOTSPOT -> uiText(R.string.ui_bilingual_a_15, "Hotspot")
        CALL -> uiText(R.string.ui_bilingual_a_46, "Calls")
        MUSIC -> uiText(R.string.ui_bilingual_a_47, "Music")
        NOTIFICATION -> uiText(R.string.ui_bilingual_a_48, "Notifications")
        NAVIGATION -> uiText(R.string.ui_bilingual_a_19, "Navigation")
        LIVE_ACTIVITY -> uiText(R.string.ui_bilingual_a_49, "Live")
        DOWNLOAD -> uiText(R.string.ui_bilingual_a_21, "Downloads")
        UPLOAD -> uiText(R.string.ui_bilingual_a_22, "Uploads")
        BACKUP -> uiText(R.string.ui_bilingual_a_50, "Backups")
        FILE_COPY_MOVE -> uiText(R.string.ui_bilingual_a_51, "Copy / move")
        FILE_DELETE -> uiText(R.string.ui_bilingual_a_52, "Delete")
        APP_INSTALL -> uiText(R.string.ui_bilingual_a_53, "Installs")
        FLASHLIGHT -> uiText(R.string.ui_bilingual_a_27, "Flashlight")
        SCREEN_RECORDING -> uiText(R.string.ui_bilingual_a_54, "Screen rec.")
        AUDIO_RECORDING -> uiText(R.string.ui_bilingual_a_55, "Audio rec.")
        TIMER -> uiText(R.string.ui_bilingual_a_30, "Timer")
        STOPWATCH -> uiText(R.string.ui_bilingual_a_31, "Stopwatch")
        FACE_UNLOCK -> uiText(R.string.ui_bilingual_a_56, "Face ID")
    }

    val displayGroup: String get() = when (group) {
        "Power" -> uiText(R.string.ui_bilingual_a_57, "Power")
        "Connectivity" -> uiText(R.string.ui_bilingual_a_58, "Connectivity")
        "Activities" -> uiText(R.string.ui_bilingual_a_59, "Activities")
        else -> group
    }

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
