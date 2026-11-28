/*
 * Smart Island (2026)
 * © Animesh Gupta — github.com/agupta07505
 * Licensed under the GNU GPL v3 License
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 */

package com.agupta07505.smartisland.ui.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Gesture
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Swipe
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import com.agupta07505.smartisland.ui.glass.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.agupta07505.smartisland.data.SmartIslandSettings
import com.agupta07505.smartisland.model.SwipeAction

// What each gesture does right now.

private data class GestureLine(val icon: ImageVector, val gesture: String, val result: String)

private data class GestureGroup(val title: String, val note: String?, val lines: List<GestureLine>)

@Composable
private fun actionText(id: String, default: SwipeAction, enabled: Boolean): String =
    if (!enabled) "Desactivado (ajuste anterior)" else getSwipeActionTitle(SwipeAction.fromId(id, default))

@Composable
private fun gestureGroups(settings: SmartIslandSettings): List<GestureGroup> {
    val pill = settings.enablePillSwipeActions
    val card = settings.enableSwipeActions
    val longPress = SwipeAction.fromId(settings.longPressAction, SwipeAction.TogglePill)
    val longPressTitle = getSwipeActionTitle(longPress)
    val longPressText = if (settings.enableAppShortcuts) {
        "On a glyph: opens your quick-launch apps (see Quick-launch window below). In the middle band: $longPressTitle. " +
            "If the middle band is clear of the camera hole, a long press anywhere on the pill opens the apps. In landscape the pill always opens them."
    } else {
        "$longPressTitle, anywhere on the pill."
    }
    return listOf(
        GestureGroup(
            title = "Isla contraída (cápsula)",
            note = "Three touch areas: the glyph on the left, the glyph-free middle band over the camera spot, and the glyph or value on the right. Swipes follow your finger. Pull back before letting go to cancel.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap a glyph (left or right)", "Expands that event. On an auto-hidden pill it brings the pill back."),
                GestureLine(
                    Icons.Rounded.TouchApp, "Tap the middle band",
                    "Portrait, with cards on the island: puts every card away at once (the close with its first step skipped). " +
                        "With only an idle widget or nothing on the pill: brings back cards the idle timeout put away, when there are any. " +
                        "Landscape: the pill is not over the camera, so the whole pill expands."
                ),
                GestureLine(Icons.Rounded.Swipe, "Deslizar a la izquierda", actionText(settings.pillSwipeLeftAction, SwipeAction.PreviousNotification, pill)),
                GestureLine(Icons.Rounded.Swipe, "Deslizar a la derecha", actionText(settings.pillSwipeRightAction, SwipeAction.NextNotification, pill)),
                GestureLine(Icons.Rounded.ArrowUpward, "Deslizar hacia arriba", actionText(settings.pillSwipeUpAction, SwipeAction.DismissCurrent, pill)),
                GestureLine(Icons.Rounded.ArrowDownward, "Deslizar hacia abajo", "Expands the island (fixed, cannot be changed)."),
                GestureLine(Icons.Rounded.TouchApp, "Mantener pulsado", longPressText),
            )
        ),
        GestureGroup(
            title = "Orificio de la cámara",
            note = "Where the pill's middle band does not reach the real camera hole, the hole sits outside the pill and gets its own touch target (at least finger-sized). If the band covers the hole, the band rules above apply. Notch mode counts as covering: the pill is the notch.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap the camera hole", "Nothing. Only a long press is handled there, so a stray tap on the hole never expands or closes anything."),
                GestureLine(Icons.Rounded.TouchApp, "Long press the camera hole", "$longPressTitle. It never opens the quick-launch apps; that is the pill's own long press."),
                GestureLine(Icons.Rounded.TouchApp, "Tap or hold the middle band (hole covered)", "Same as the middle band above: tap puts the cards away, long press runs $longPressTitle, and the glyphs on either side open the apps."),
            )
        ),
        GestureGroup(
            title = "Segunda y tercera cápsula",
            note = "The smaller pills beside the main one that show other events. Expanded, the second pill sits on the camera spot.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap the second pill", "Brings that event to the main pill and expands the island if it was collapsed."),
                GestureLine(Icons.Rounded.TouchApp, "Tap the second pill, expanded, card has siblings", "It shows three lines and opens the list of that app's other cards. A second tap closes the list."),
                GestureLine(Icons.Rounded.TouchApp, "Tap the third pill", "Switches to that event, and expands the island if it was collapsed."),
                GestureLine(Icons.Rounded.TouchApp, "Landscape: the pill beside an open card", "Tap swaps to the other stored card. It takes the pill swipes and the long press just like the main pill."),
            )
        ),
        GestureGroup(
            title = "Burbuja en reposo",
            note = "The small circle that stays when there are no cards, mostly seen in landscape. Portrait has no separate circle: the middle band of the pill does its job.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tocar", "Brings back cards that the idle timeout put away. Landscape, while a card is on the island, the circle stays as a small control: one tap puts every card away at once and the circle swells, then settles."),
                GestureLine(Icons.Rounded.TouchApp, "Mantener pulsado", "$longPressTitle (hides or shows the pill by default). It never opens the quick-launch apps."),
            )
        ),
        GestureGroup(
            title = "Widgets en reposo (reloj, tiempo y otros)",
            note = "Shown on the pill when no card is.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap the glyph or the value", "Grows the pill into the small widget island. Tap again to close it."),
                GestureLine(Icons.Rounded.TouchApp, "Tap the middle band", "Brings back the stored cards, when there are any; otherwise nothing."),
                GestureLine(Icons.Rounded.TouchApp, "Tap outside the widget island", "Closes it. Taps on the island itself stay on it."),
                GestureLine(Icons.Rounded.Swipe, "Swipe the widget pill", "Works even when the pill swipe actions are switched off. The small round circle keeps its own behaviour."),
            )
        ),
        GestureGroup(
            title = "Cápsula oculta",
            note = "After a long press hides it, or when Auto-hide has tucked it away. Its spot stays touchable.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap its spot", "Auto-hidden: brings the pill back. Idle with cards put away: brings them back. Cards on the island: expands."),
            )
        ),
        GestureGroup(
            title = "Tarjeta expandida",
            note = "Touch anywhere on the open card.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap the card", "Opens the app the card came from."),
                GestureLine(Icons.Rounded.TouchApp, "Tap the middle of the top edge", "Portrait: that is the camera spot. It closes the island with the second pill's merge, then puts the cards away. A long press there runs $longPressTitle. The glyphs on either side keep switching cards."),
                GestureLine(Icons.Rounded.TouchApp, "Tap outside the card", "Closes things in order: an open picture first, then an open sibling list, then the island collapses back into the pill."),
                GestureLine(Icons.Rounded.ArrowUpward, "Deslizar hacia arriba", actionText(settings.swipeUpAction, SwipeAction.DismissCurrent, card) + ". Inside a card with several steps it goes back one step first."),
                GestureLine(Icons.Rounded.DeleteSweep, "Mantener pulsado y deslizar hacia arriba", actionText(settings.swipeHoldUpAction, SwipeAction.DismissAll, card) + ". Hold about 300 ms until you feel the pulse, then swipe."),
                GestureLine(Icons.Rounded.ArrowDownward, "Deslizar hacia abajo", "Opens expandable text, a picture or a sticker when the card has one; otherwise nothing (fixed)."),
                GestureLine(Icons.Rounded.Swipe, "Deslizar a la izquierda", actionText(settings.swipeLeftAction, SwipeAction.None, card)),
                GestureLine(Icons.Rounded.Swipe, "Deslizar a la derecha", actionText(settings.swipeRightAction, SwipeAction.None, card)),
                GestureLine(Icons.Rounded.ArrowDownward, "Pull the handle", "The handle at the card's bottom edge opens the floating window with a longer, calmer pull (when Floating window is on)."),
            )
        ),
        GestureGroup(
            title = "Etapas de la tarjeta: texto, imágenes y stickers",
            note = "Step by step: text, preview (last text and last picture), reader (all text and thumbnails), then the picture. Stickers have no steps. In these steps the normal swipe actions are off.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap the arrow", "Opens the next step. The arrow beside a thumbnail opens that picture at full size."),
                GestureLine(Icons.Rounded.ArrowDownward, "Deslizar hacia abajo", "One step deeper. The island follows your finger and finishes the step when you pass the halfway point."),
                GestureLine(Icons.Rounded.ArrowUpward, "Deslizar hacia arriba", "One step back, and it never dismisses the card. The island stays in place."),
                GestureLine(Icons.Rounded.Swipe, "Swipe left or right", "Nothing, and not mistaken for a tap either."),
                GestureLine(Icons.Rounded.TouchApp, "Tap a picture in the picker", "Opens it. With two or more pictures the picker's own taps stay with it; the card's tap does not open the app there."),
                GestureLine(Icons.Rounded.ArrowUpward, "Scroll the reader text", "A drag the text consumes is its own and fires nothing else. Stopping a flinging reader with a touch is never a tap."),
            )
        ),
        GestureGroup(
            title = "Lista de tarjetas de la misma aplicación",
            note = "Opened by the second pill while the card has siblings.",
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap a row", "Shows that card."),
                GestureLine(Icons.Rounded.Swipe, "Drag on the rows", "Scrolls the list. A drag that starts on its header is an island swipe."),
                GestureLine(Icons.Rounded.TouchApp, "Tap the second pill again, or outside", "Closes the list."),
            )
        ),
        GestureGroup(
            title = "Ventana de acceso rápido",
            note = "Opened by the long press above (App Shortcuts must be on). With no cards on the island, any drag in it belongs to the window.",
            lines = listOf(
                GestureLine(Icons.Rounded.ArrowUpward, "Swipe up or down", "Switches between your apps and the Utilities page, and loops."),
                GestureLine(Icons.Rounded.Swipe, "Swipe left or right", "Switches between Apps and Recents (when Recents is on)."),
                GestureLine(Icons.Rounded.TouchApp, "Tap an app", "Opens it full screen."),
                GestureLine(Icons.Rounded.TouchApp, "Long press an app", "App info, Floating window or Split screen. Keep dragging to move it or drop it on another app to make a folder."),
                GestureLine(Icons.Rounded.TouchApp, "Tap outside", "Closes the window."),
            )
        ),
        GestureGroup(
            title = "Panel de herramientas",
            note = null,
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, "Tap a tile", "Runs it: flashlight, Wi-Fi, timer, stopwatch and the rest. The timer asks for a length first."),
                GestureLine(Icons.Rounded.ArrowUpward, "Swipe on a scrolling widget's edge", "A widget that scrolls up and down keeps its own swipes, so use the thin strip on its left or right edge to go back to the apps page."),
            )
        ),
    )
}

/** The full list of gestures, grouped by where they happen. Shows the actions as they are set right now. */
@Composable
fun GestureReferenceCard(settings: SmartIslandSettings) {
    val groups = gestureGroups(settings)
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconBadge(Icons.Rounded.Gesture, size = 36)
                Column {
                    Text("Todos los gestos", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "Consulta la acción de cada gesto. Puedes cambiarlas en las tarjetas anteriores.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            groups.forEachIndexed { index, group ->
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                Text(group.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                group.note?.let {
                    Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                group.lines.forEach { line ->
                    Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        IconBadge(line.icon, size = 30)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(line.gesture, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            Text(line.result, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 17.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun IconBadge(icon: ImageVector, size: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size((size * 0.55f).dp))
    }
}

// The tour for new users: a few steps, one idea each, in the order a person meets them.

private data class TourStep(val icon: ImageVector, val title: String, val points: List<String>, val tip: String)

@Composable
private fun tourSteps(settings: SmartIslandSettings): List<TourStep> {
    val left = getSwipeActionTitle(SwipeAction.fromId(settings.pillSwipeLeftAction, SwipeAction.PreviousNotification))
    val right = getSwipeActionTitle(SwipeAction.fromId(settings.pillSwipeRightAction, SwipeAction.NextNotification))
    val up = getSwipeActionTitle(SwipeAction.fromId(settings.pillSwipeUpAction, SwipeAction.DismissCurrent))
    val cardUp = getSwipeActionTitle(SwipeAction.fromId(settings.swipeUpAction, SwipeAction.DismissCurrent))
    val cardHold = getSwipeActionTitle(SwipeAction.fromId(settings.swipeHoldUpAction, SwipeAction.DismissAll))
    return listOf(
        TourStep(
            Icons.Rounded.Gesture, "Conoce tu isla",
            listOf(
                "Nova Island muestra llamadas, música, temporizadores, carga, descargas y notificaciones alrededor de la cámara frontal.",
                "Comienza como una cápsula pequeña. Toca para abrir sus tarjetas.",
                "Necesita algunos permisos para funcionar. La pantalla Permisos te guía para concederlos."
            ),
            "¿Todavía no hay tarjetas? Reproduce música o inicia un temporizador para probar la isla."
        ),
        TourStep(
            Icons.Rounded.TouchApp, "Toca para abrir",
            listOf(
                "Toca un icono de la cápsula para expandirlo en una tarjeta con sus botones.",
                "Toca el centro vacío sobre la cámara para guardar las tarjetas. Con la isla abierta, ese mismo punto superior la cierra.",
                "Toca la tarjeta para abrir su aplicación.",
                "Toca fuera de la tarjeta para cerrarla.",
                "Toca una cápsula secundaria para traer su evento al frente."
            ),
            "Un toque recupera la cápsula oculta. Tocar únicamente la cámara no hace nada."
        ),
        TourStep(
            Icons.Rounded.Swipe, "Desliza la cápsula",
            listOf(
                "A la izquierda: $left.",
                "A la derecha: $right.",
                "Hacia arriba: $up.",
                "Hacia abajo: expande la isla."
            ),
            "La isla sigue tu dedo. Retrocede antes de soltar para cancelar."
        ),
        TourStep(
            Icons.Rounded.TouchApp, "Mantener pulsado",
            listOf(
                if (settings.enableAppShortcuts) {
                    "Mantén pulsada la cápsula para abrir los accesos rápidos. Fija tus favoritas en Accesos directos."
                } else {
                    "Mantén pulsada la cápsula para ocultarla o mostrarla."
                },
                "Mantén pulsada la cámara si queda fuera de la cápsula, o su zona central: ejecuta la acción de pulsación prolongada (ocultar o mostrar por defecto).",
                "En la burbuja de reposo, una pulsación prolongada oculta o muestra la cápsula."
            ),
            "¿Prefieres ocultar o mostrar la cápsula? Desactiva los accesos directos o cambia la acción de pulsación prolongada."
        ),
        TourStep(
            Icons.Rounded.ArrowUpward, "En la tarjeta abierta",
            listOf(
                "Hacia arriba: $cardUp.",
                "Mantén pulsado hasta sentir la vibración y desliza hacia arriba: $cardHold.",
                "Desliza hacia abajo para abrir texto largo, imágenes y stickers por etapas. Hacia arriba retrocede una etapa.",
                "Arrastra la barra inferior de la tarjeta para abrir la aplicación en una ventana flotante."
            ),
            "Los botones de la tarjeta pertenecen a la aplicación: Responder, Pausar o Detener funcionan como en el panel de notificaciones."
        ),
        TourStep(
            Icons.Rounded.Apps, "Accesos rápidos y herramientas",
            listOf(
                "En el lanzador, desliza hacia arriba o abajo para alternar entre aplicaciones y herramientas.",
                "Desliza a izquierda o derecha para ver Recientes, si está activado.",
                "Las herramientas funcionan con un toque: linterna, Wi-Fi, temporizador, cronómetro, captura y más. También puedes añadir widgets.",
                "Un widget desplazable tiene una franja estrecha a cada lado para volver a las aplicaciones."
            ),
            "Edita la cuadrícula en Accesos directos."
        ),
        TourStep(
            Icons.Rounded.Tune, "Personaliza tu isla",
            listOf(
                "Cambia o desactiva cada acción desde la pantalla Gestos.",
                "¿Demasiado sensible o rígida? Ajusta la sensibilidad a Baja, Normal o Alta.",
                "En Ajustes también puedes cambiar la vibración, la velocidad y los colores."
            ),
            "Puedes volver a abrir esta guía desde la parte superior de Gestos."
        ),
    )
}

/**
 * The new-user tour: a dialog of steps with Back / Next. Reached from the welcome dialog and from the top of the
 * Gestures screen. [onFinish] is called by Done, by Skip and by tapping outside.
 */
@Composable
fun NewUserTour(settings: SmartIslandSettings, onFinish: () -> Unit) {
    val steps = tourSteps(settings)
    var index by rememberSaveable { mutableIntStateOf(0) }
    val step = steps[index.coerceIn(0, steps.lastIndex)]
    val last = index >= steps.lastIndex
    Dialog(onDismissRequest = onFinish, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .padding(12.dp),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Column(modifier = Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Paso ${index + 1} de ${steps.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    if (!last) TextButton(onClick = onFinish) { Text("Omitir") }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    steps.indices.forEach { i ->
                        Box(
                            Modifier
                                .height(4.dp)
                                .weight(1f)
                                .clip(RoundedCornerShape(2.dp))
                                .background(
                                    if (i <= index) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                                )
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    IconBadge(step.icon, size = 48)
                    Text(step.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    step.points.forEach { point ->
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                            Box(
                                Modifier
                                    .padding(top = 7.dp)
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary)
                            )
                            Text(point, style = MaterialTheme.typography.bodyMedium, lineHeight = 20.sp, modifier = Modifier.weight(1f))
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            Text(step.tip, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 17.sp)
                        }
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (index > 0) {
                        TextButton(onClick = { index -= 1 }) { Text("Atrás") }
                    }
                    Spacer(Modifier.weight(1f))
                    Button(onClick = { if (last) onFinish() else index += 1 }, shape = RoundedCornerShape(14.dp)) {
                        Text(if (last) "Listo" else "Siguiente", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

/** The card at the top of the Gestures screen that opens the tour. */
@Composable
fun NewUserTourCard(onStart: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onStart),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            IconBadge(Icons.Rounded.Lightbulb, size = 40)
            Column(modifier = Modifier.weight(1f)) {
                Text("¿Es tu primera vez en Nova Island?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    "Descubre los gestos en un minuto.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text("Comenzar", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        }
    }
}
