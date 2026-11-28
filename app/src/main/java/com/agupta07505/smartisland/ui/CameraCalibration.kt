package com.agupta07505.smartisland.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.agupta07505.smartisland.data.SmartIslandSettings
import com.agupta07505.smartisland.model.CutoutArea

/** Transient, noninteractive guide; no service or polling while the calibration page is closed. */
internal object CameraCalibration {
    var area by mutableStateOf<CutoutArea?>(null)
}

@Composable
internal fun CameraCalibrationGuide(settings: SmartIslandSettings, layout: IslandLayout, fullWidth: Boolean) {
    val area = CameraCalibration.area ?: return
    val diameter = minOf(area.widthDp, area.heightDp).coerceIn(4f, 32f)
    val extent = diameter + 4f
    val screenCentre = androidx.compose.ui.platform.LocalConfiguration.current.screenWidthDp / 2f
    Canvas(
        Modifier.size(extent.dp).graphicsLayer {
            val originX = if (fullWidth) 0f else layout.groupCenter.value - screenCentre
            translationX = (area.centreXDp - originX).dp.toPx()
            translationY = (area.topDp + area.heightDp / 2f - settings.yOffset - layout.topShift.value.coerceAtLeast(0f) - extent / 2f).dp.toPx()
        }
    ) {
        val radius = diameter.dp.toPx() / 2f
        drawCircle(Color.Black, radius, style = Stroke(width = 3.dp.toPx()))
        drawCircle(Color(0xFF00F5D4), radius, style = Stroke(width = 1.5.dp.toPx()))
        drawCircle(Color.White, radius = 1.dp.toPx())
    }
}
