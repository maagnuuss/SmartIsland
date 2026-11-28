/*
 * Smart Island (2026)
 * © Animesh Gupta — github.com/agupta07505
 * Licensed under the GNU GPL v3 License
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 */

package com.agupta07505.smartisland.ui.sections

import com.agupta07505.smartisland.R
import com.agupta07505.smartisland.util.uiText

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
    if (!enabled) uiText(R.string.ui_bilingual_a_132, "Off (switched off above)") else getSwipeActionTitle(SwipeAction.fromId(id, default))

@Composable
private fun gestureGroups(settings: SmartIslandSettings): List<GestureGroup> {
    val pill = settings.enablePillSwipeActions
    val card = settings.enableSwipeActions
    val longPress = SwipeAction.fromId(settings.longPressAction, SwipeAction.TogglePill)
    val longPressTitle = getSwipeActionTitle(longPress)
    val longPressText = if (settings.enableAppShortcuts) {
        uiText(R.string.ui_extra_d_24, "On a glyph: opens your quick-launch apps (see Quick-launch window below). In the middle band: $longPressTitle. ", longPressTitle) +
            uiText(R.string.ui_extra_d_25, "If the middle band is clear of the camera hole, a long press anywhere on the pill opens the apps. In landscape the pill always opens them.")
    } else {
        uiText(R.string.ui_extra_d_26, "$longPressTitle, anywhere on the pill.", longPressTitle)
    }
    return listOf(
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_133, "Collapsed island (the pill)"),
            note = uiText(R.string.ui_extra_d_27, "Three touch areas: the glyph on the left, the glyph-free middle band over the camera spot, and the glyph or value on the right. Swipes follow your finger. Pull back before letting go to cancel."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_28, "Tap a glyph (left or right)"), uiText(R.string.ui_extra_d_29, "Expands that event. On an auto-hidden pill it brings the pill back.")),
                GestureLine(
                    Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_30, "Tap the middle band"),
                    uiText(R.string.ui_extra_d_31, "Portrait, with cards on the island: puts every card away at once (the close with its first step skipped). ") +
                        uiText(R.string.ui_extra_d_32, "With only an idle widget or nothing on the pill: brings back cards the idle timeout put away, when there are any. ") +
                        uiText(R.string.ui_extra_d_33, "Landscape: the pill is not over the camera, so the whole pill expands.")
                ),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_bilingual_a_134, "Swipe left"), actionText(settings.pillSwipeLeftAction, SwipeAction.PreviousNotification, pill)),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_bilingual_a_135, "Swipe right"), actionText(settings.pillSwipeRightAction, SwipeAction.NextNotification, pill)),
                GestureLine(Icons.Rounded.ArrowUpward, uiText(R.string.ui_bilingual_a_136, "Swipe up"), actionText(settings.pillSwipeUpAction, SwipeAction.DismissCurrent, pill)),
                GestureLine(Icons.Rounded.ArrowDownward, uiText(R.string.ui_bilingual_a_137, "Swipe down"), uiText(R.string.ui_extra_d_34, "Expands the island (fixed, cannot be changed).")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_bilingual_a_138, "Long press"), longPressText),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_139, "Camera hole"),
            note = uiText(R.string.ui_extra_d_35, "Where the pill's middle band does not reach the real camera hole, the hole sits outside the pill and gets its own touch target (at least finger-sized). If the band covers the hole, the band rules above apply. Notch mode counts as covering: the pill is the notch."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_36, "Tap the camera hole"), uiText(R.string.ui_extra_d_37, "Nothing. Only a long press is handled there, so a stray tap on the hole never expands or closes anything.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_38, "Long press the camera hole"), uiText(R.string.ui_extra_d_39, "$longPressTitle. It never opens the quick-launch apps; that is the pill's own long press.", longPressTitle)),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_40, "Tap or hold the middle band (hole covered)"), uiText(R.string.ui_extra_d_41, "Same as the middle band above: tap puts the cards away, long press runs $longPressTitle, and the glyphs on either side open the apps.", longPressTitle)),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_140, "Second and third pill"),
            note = uiText(R.string.ui_extra_d_42, "The smaller pills beside the main one that show other events. Expanded, the second pill sits on the camera spot."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_43, "Tap the second pill"), uiText(R.string.ui_extra_d_44, "Brings that event to the main pill and expands the island if it was collapsed.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_45, "Tap the second pill, expanded, card has siblings"), uiText(R.string.ui_extra_d_46, "It shows three lines and opens the list of that app's other cards. A second tap closes the list.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_47, "Tap the third pill"), uiText(R.string.ui_extra_d_48, "Switches to that event, and expands the island if it was collapsed.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_49, "Landscape: the pill beside an open card"), uiText(R.string.ui_extra_d_50, "Tap swaps to the other stored card. It takes the pill swipes and the long press just like the main pill.")),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_141, "Idle circle"),
            note = uiText(R.string.ui_extra_d_51, "The small circle that stays when there are no cards, mostly seen in landscape. Portrait has no separate circle: the middle band of the pill does its job."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_bilingual_a_142, "Tap"), uiText(R.string.ui_extra_d_52, "Brings back cards that the idle timeout put away. Landscape, while a card is on the island, the circle stays as a small control: one tap puts every card away at once and the circle swells, then settles.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_bilingual_a_138, "Long press"), uiText(R.string.ui_extra_d_53, "$longPressTitle (hides or shows the pill by default). It never opens the quick-launch apps.", longPressTitle)),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_143, "Idle widgets (clock, weather and the rest)"),
            note = uiText(R.string.ui_extra_d_54, "Shown on the pill when no card is."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_55, "Tap the glyph or the value"), uiText(R.string.ui_extra_d_56, "Grows the pill into the small widget island. Tap again to close it.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_30, "Tap the middle band"), uiText(R.string.ui_extra_d_57, "Brings back the stored cards, when there are any; otherwise nothing.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_58, "Tap outside the widget island"), uiText(R.string.ui_extra_d_59, "Closes it. Taps on the island itself stay on it.")),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_extra_d_60, "Swipe the widget pill"), uiText(R.string.ui_extra_d_61, "Works even when the pill swipe actions are switched off. The small round circle keeps its own behaviour.")),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_144, "Hidden pill"),
            note = uiText(R.string.ui_extra_d_62, "After a long press hides it, or when Auto-hide has tucked it away. Its spot stays touchable."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_63, "Tap its spot"), uiText(R.string.ui_extra_d_64, "Auto-hidden: brings the pill back. Idle with cards put away: brings them back. Cards on the island: expands.")),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_145, "Expanded card"),
            note = uiText(R.string.ui_extra_d_65, "Touch anywhere on the open card."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_66, "Tap the card"), uiText(R.string.ui_extra_d_67, "Opens the app the card came from.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_68, "Tap the middle of the top edge"), uiText(R.string.ui_extra_d_69, "Portrait: that is the camera spot. It closes the island with the second pill's merge, then puts the cards away. A long press there runs $longPressTitle. The glyphs on either side keep switching cards.", longPressTitle)),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_70, "Tap outside the card"), uiText(R.string.ui_extra_d_71, "Closes things in order: an open picture first, then an open sibling list, then the island collapses back into the pill.")),
                GestureLine(Icons.Rounded.ArrowUpward, uiText(R.string.ui_bilingual_a_136, "Swipe up"), actionText(settings.swipeUpAction, SwipeAction.DismissCurrent, card) + uiText(R.string.ui_extra_d_72, ". Inside a card with several steps it goes back one step first.")),
                GestureLine(Icons.Rounded.DeleteSweep, uiText(R.string.ui_bilingual_a_146, "Hold, then swipe up"), actionText(settings.swipeHoldUpAction, SwipeAction.DismissAll, card) + uiText(R.string.ui_extra_d_73, ". Hold about 300 ms until you feel the pulse, then swipe.")),
                GestureLine(Icons.Rounded.ArrowDownward, uiText(R.string.ui_bilingual_a_137, "Swipe down"), uiText(R.string.ui_extra_d_74, "Opens expandable text, a picture or a sticker when the card has one; otherwise nothing (fixed).")),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_bilingual_a_134, "Swipe left"), actionText(settings.swipeLeftAction, SwipeAction.None, card)),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_bilingual_a_135, "Swipe right"), actionText(settings.swipeRightAction, SwipeAction.None, card)),
                GestureLine(Icons.Rounded.ArrowDownward, uiText(R.string.ui_extra_d_75, "Pull the handle"), uiText(R.string.ui_extra_d_76, "The handle at the card's bottom edge opens the floating window with a longer, calmer pull (when Floating window is on).")),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_147, "Card steps: long text, pictures, stickers"),
            note = uiText(R.string.ui_extra_d_77, "Step by step: text, preview (last text and last picture), reader (all text and thumbnails), then the picture. Stickers have no steps. In these steps the normal swipe actions are off."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_78, "Tap the arrow"), uiText(R.string.ui_extra_d_79, "Opens the next step. The arrow beside a thumbnail opens that picture at full size.")),
                GestureLine(Icons.Rounded.ArrowDownward, uiText(R.string.ui_bilingual_a_137, "Swipe down"), uiText(R.string.ui_extra_d_80, "One step deeper. The island follows your finger and finishes the step when you pass the halfway point.")),
                GestureLine(Icons.Rounded.ArrowUpward, uiText(R.string.ui_bilingual_a_136, "Swipe up"), uiText(R.string.ui_extra_d_81, "One step back, and it never dismisses the card. The island stays in place.")),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_extra_d_82, "Swipe left or right"), uiText(R.string.ui_extra_d_83, "Nothing, and not mistaken for a tap either.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_84, "Tap a picture in the picker"), uiText(R.string.ui_extra_d_85, "Opens it. With two or more pictures the picker's own taps stay with it; the card's tap does not open the app there.")),
                GestureLine(Icons.Rounded.ArrowUpward, uiText(R.string.ui_extra_d_86, "Scroll the reader text"), uiText(R.string.ui_extra_d_87, "A drag the text consumes is its own and fires nothing else. Stopping a flinging reader with a touch is never a tap.")),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_148, "Sibling list (cards from the same app)"),
            note = uiText(R.string.ui_extra_d_88, "Opened by the second pill while the card has siblings."),
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_89, "Tap a row"), uiText(R.string.ui_extra_d_90, "Shows that card.")),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_extra_d_91, "Drag on the rows"), uiText(R.string.ui_extra_d_92, "Scrolls the list. A drag that starts on its header is an island swipe.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_93, "Tap the second pill again, or outside"), uiText(R.string.ui_extra_d_94, "Closes the list.")),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_149, "Quick-launch window"),
            note = uiText(R.string.ui_extra_d_95, "Opened by the long press above (App Shortcuts must be on). With no cards on the island, any drag in it belongs to the window."),
            lines = listOf(
                GestureLine(Icons.Rounded.ArrowUpward, uiText(R.string.ui_extra_d_96, "Swipe up or down"), uiText(R.string.ui_extra_d_97, "Switches between your apps and the Utilities page, and loops.")),
                GestureLine(Icons.Rounded.Swipe, uiText(R.string.ui_extra_d_82, "Swipe left or right"), uiText(R.string.ui_extra_d_98, "Switches between Apps and Recents (when Recents is on).")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_99, "Tap an app"), uiText(R.string.ui_extra_d_100, "Opens it full screen.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_101, "Long press an app"), uiText(R.string.ui_extra_d_102, "App info, Floating window or Split screen. Keep dragging to move it or drop it on another app to make a folder.")),
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_103, "Tap outside"), uiText(R.string.ui_extra_d_104, "Closes the window.")),
            )
        ),
        GestureGroup(
            title = uiText(R.string.ui_bilingual_a_150, "Utilities page"),
            note = null,
            lines = listOf(
                GestureLine(Icons.Rounded.TouchApp, uiText(R.string.ui_extra_d_105, "Tap a tile"), uiText(R.string.ui_extra_d_106, "Runs it: flashlight, Wi-Fi, timer, stopwatch and the rest. The timer asks for a length first.")),
                GestureLine(Icons.Rounded.ArrowUpward, uiText(R.string.ui_extra_d_107, "Swipe on a scrolling widget's edge"), uiText(R.string.ui_extra_d_108, "A widget that scrolls up and down keeps its own swipes, so use the thin strip on its left or right edge to go back to the apps page.")),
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
                    Text(uiText(R.string.ui_bilingual_a_151, "All gestures"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        uiText(R.string.ui_bilingual_a_152, "What every touch does right now. Change the actions in the cards above."),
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
            Icons.Rounded.Gesture, uiText(R.string.ui_bilingual_a_153, "Meet your island"),
            listOf(
                uiText(R.string.ui_bilingual_a_154, "Nova Island sits around your camera cutout and shows what is happening: calls, music, timers, charging, downloads and notifications."),
                uiText(R.string.ui_bilingual_a_155, "It starts small, as the pill. Everything else opens from it with a touch."),
                uiText(R.string.ui_bilingual_a_156, "It needs a few permissions to work. The Permissions screen in the app walks you through them.")
            ),
            uiText(R.string.ui_bilingual_a_157, "No cards yet? Play some music or start a timer and the pill will show it.")
        ),
        TourStep(
            Icons.Rounded.TouchApp, uiText(R.string.ui_bilingual_a_158, "Tap to open"),
            listOf(
                uiText(R.string.ui_bilingual_a_159, "Tap a glyph on the pill once to expand it into a full card with its buttons."),
                uiText(R.string.ui_bilingual_a_160, "Tap the empty middle of the pill, over the camera spot, to put the cards away. Open, the same spot at the top closes the island."),
                uiText(R.string.ui_bilingual_a_161, "Tap the card to open the app it came from."),
                uiText(R.string.ui_bilingual_a_162, "Tap anywhere outside the card to close it again."),
                uiText(R.string.ui_bilingual_a_163, "Tap a smaller pill beside the main one to bring that event forward.")
            ),
            uiText(R.string.ui_bilingual_a_164, "On a hidden pill, one tap brings it back. Tapping the bare camera hole itself does nothing.")
        ),
        TourStep(
            Icons.Rounded.Swipe, uiText(R.string.ui_bilingual_a_165, "Swipe the pill"),
            listOf(
                uiText(R.string.ui_bilingual_a_166, "Swipe left: $left.", left),
                uiText(R.string.ui_bilingual_a_167, "Swipe right: $right.", right),
                uiText(R.string.ui_bilingual_a_168, "Swipe up: $up.", up),
                uiText(R.string.ui_bilingual_a_169, "Swipe down: expands the island.")
            ),
            uiText(R.string.ui_bilingual_a_170, "The island follows your finger. Change your mind halfway and pull back to cancel.")
        ),
        TourStep(
            Icons.Rounded.TouchApp, uiText(R.string.ui_bilingual_a_138, "Long press"),
            listOf(
                if (settings.enableAppShortcuts) {
                    uiText(R.string.ui_bilingual_a_171, "Long press the pill to open your quick-launch apps. Pin your favourites under App Shortcuts.")
                } else {
                    uiText(R.string.ui_bilingual_a_172, "Long press the pill to hide or show it.")
                },
                uiText(R.string.ui_bilingual_a_173, "Long press the camera hole itself, when it sits outside the pill, or the middle band: the normal long press action, so hide or show by default."),
                uiText(R.string.ui_bilingual_a_174, "On the small idle circle, a long press hides or shows the pill.")
            ),
            uiText(R.string.ui_bilingual_a_175, "Prefer hide / show on the pill? Turn App Shortcuts off, or change the long press action.")
        ),
        TourStep(
            Icons.Rounded.ArrowUpward, uiText(R.string.ui_bilingual_a_176, "On the open card"),
            listOf(
                uiText(R.string.ui_bilingual_a_177, "Swipe up: $cardUp.", cardUp),
                uiText(R.string.ui_bilingual_a_178, "Hold for a moment until you feel a pulse, then swipe up: $cardHold.", cardHold),
                uiText(R.string.ui_bilingual_a_179, "Swipe down opens long text, pictures and stickers when the card has them, one step at a time. Swipe up goes one step back."),
                uiText(R.string.ui_bilingual_a_180, "Pull the handle at the card's bottom edge to open the app in a floating window.")
            ),
            uiText(R.string.ui_bilingual_a_181, "Buttons on a card are the app's own, so Reply, Pause or Stop work just like in the shade.")
        ),
        TourStep(
            Icons.Rounded.Apps, uiText(R.string.ui_bilingual_a_182, "Quick-launch and utilities"),
            listOf(
                uiText(R.string.ui_bilingual_a_183, "In the quick-launch window, swipe up or down to switch between your apps and the Utilities page."),
                uiText(R.string.ui_bilingual_a_184, "Swipe left or right for Recents, when it is on."),
                uiText(R.string.ui_bilingual_a_185, "Utilities are one-tap tiles: flashlight, Wi-Fi, timer, stopwatch, screenshot and more. You can add widgets too."),
                uiText(R.string.ui_bilingual_a_186, "A widget that scrolls up and down has a thin edge strip on each side that swipes back to the apps.")
            ),
            uiText(R.string.ui_bilingual_a_187, "Edit the grid under App Shortcuts.")
        ),
        TourStep(
            Icons.Rounded.Tune, uiText(R.string.ui_bilingual_a_188, "Make it yours"),
            listOf(
                uiText(R.string.ui_bilingual_a_189, "Every swipe action can be changed on the Gestures screen, or switched off."),
                uiText(R.string.ui_bilingual_a_190, "Too twitchy or too stiff? Set Gesture sensitivity to Low, Normal or High."),
                uiText(R.string.ui_bilingual_a_191, "Vibration strength, animation speed and colours are in Settings too.")
            ),
            uiText(R.string.ui_bilingual_a_192, "You can open this tour again any time from the top of the Gestures screen.")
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
                        uiText(R.string.ui_bilingual_a_193, "Step ${index + 1} of ${steps.size}", index + 1, steps.size),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    if (!last) TextButton(onClick = onFinish) { Text(uiText(R.string.ui_bilingual_a_194, "Skip")) }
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
                        TextButton(onClick = { index -= 1 }) { Text(uiText(R.string.ui_bilingual_a_195, "Back")) }
                    }
                    Spacer(Modifier.weight(1f))
                    Button(onClick = { if (last) onFinish() else index += 1 }, shape = RoundedCornerShape(14.dp)) {
                        Text(if (last) uiText(R.string.ui_bilingual_a_197, "Done") else uiText(R.string.ui_bilingual_a_196, "Next"), fontWeight = FontWeight.Bold)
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
                Text(uiText(R.string.ui_bilingual_a_198, "New to Nova Island?"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    uiText(R.string.ui_bilingual_a_199, "Take a one-minute tour of the gestures."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(uiText(R.string.ui_bilingual_a_200, "Start"), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        }
    }
}
