/*
 * Smart Island (2026)
 * © Animesh Gupta — github.com/agupta07505
 * Licensed under the GNU GPL v3 License
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 */

package com.agupta07505.smartisland.ui

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import kotlin.math.abs
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.agupta07505.smartisland.data.SmartIslandSettings

/**
 * Invisible touch target over the pill's spot while the pill is hidden, so tapping the area reveals the pill (auto-
 * hide), brings back put-away idle cards, or opens the shortcuts.
 */
@Composable
internal fun HiddenPillTouchTarget(
    settings: SmartIslandSettings,
    layout: IslandLayout,
    cb: IslandCallbacks,
    ui: IslandInteractionState,
    cameraArea: com.agupta07505.smartisland.model.CutoutArea? = null,
    portraitCamera: Boolean = false
) {
    if (layout.isHiding && !cb.currentExpanded) {
        val target = if (portraitCamera) com.agupta07505.smartisland.model.cutoutTouchTarget(cameraArea ?: com.agupta07505.smartisland.model.CutoutArea(settings.xOffset, settings.yOffset + (settings.height - 12f) / 2f, 12f, 12f)) else null
        val reveal: () -> Unit = {
            if (cb.currentHasIdleStoredCards) {
                ui.isAutoHidden = false
                ui.touch()
                cb.currentOnRevealIdleCards()
            } else if (cb.currentSettings.autoHidePill && ui.isAutoHidden) {
                ui.isAutoHidden = false
                ui.touch()
            } else if (cb.currentNotifications.isNotEmpty()) {
                cb.currentOnToggle()
            }
        }
        val currentReveal = androidx.compose.runtime.rememberUpdatedState(reveal)
        Box(
            modifier = Modifier
                .width((target?.widthDp ?: settings.width).dp)
                .height((target?.heightDp ?: settings.height).dp)
                .graphicsLayer {
                    translationX = (target?.centreXDp?.dp ?: layout.collapsedMainOffset).toPx()
                    translationY = ((target?.topDp ?: settings.yOffset) - settings.yOffset).coerceAtLeast(0f).dp.toPx()
                }
                .pointerInput(portraitCamera) {
                    if (!portraitCamera) {
                        detectTapGestures { currentReveal.value() }
                    } else {
                        awaitEachGesture {
                            val down = awaitFirstDown(requireUnconsumed = false)
                            val threshold = 18.dp.toPx()
                            var maxDistance = 0f
                            var deltaX = 0f
                            var deltaY = 0f
                            while (true) {
                                val change = awaitPointerEvent().changes.firstOrNull { it.id == down.id } ?: break
                                deltaX = change.position.x - down.position.x
                                deltaY = change.position.y - down.position.y
                                maxDistance = maxOf(maxDistance, abs(deltaX), abs(deltaY))
                                if (change.changedToUpIgnoreConsumed()) {
                                    val tap = maxDistance < viewConfiguration.touchSlop
                                    val sideways = abs(deltaX) >= threshold && abs(deltaX) > abs(deltaY)
                                    // HyperIsland: once cards have been hidden with a side swipe,
                                    // another left/right swipe reveals them. Neither a downward
                                    // drag nor a long press (nor a simple tap) restores the card.
                                    if (sideways || (tap && !cb.currentHasIdleStoredCards)) {
                                        change.consume()
                                        currentReveal.value()
                                    }
                                    break
                                }
                                if (!change.pressed) break
                                if (abs(deltaX) > viewConfiguration.touchSlop && abs(deltaX) > abs(deltaY)) change.consume()
                            }
                        }
                    }
                }
        )
    }
}
