package com.agupta07505.smartisland.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CameraMorphTest {
    @Test fun pillBecomesCameraSizedCircleBeforeDisappearing() {
        assertEquals(120f, CameraMorph.dimension(120f, 12f, 1f), 0.001f)
        assertEquals(12f, CameraMorph.dimension(120f, 12f, 0.32f), 0.001f)
        assertEquals(12f, CameraMorph.dimension(32f, 12f, 0.32f), 0.001f)
        assertEquals(6f, CameraMorph.radius(16f, 12f, 0.32f), 0.001f)
        assertEquals(0f, CameraMorph.dimension(120f, 12f, 0f), 0.001f)
        assertTrue(CameraMorph.shellAlpha(0.32f) > 0.99f)
        assertEquals(0f, CameraMorph.contentAlpha(0.32f), 0.001f)
    }

    @Test fun carouselDoesNotWrapOrDismissTasks() {
        assertEquals(1, CameraMorph.carouselTarget(0, 3, true))
        assertEquals(2, CameraMorph.carouselTarget(1, 3, true))
        assertEquals(-1, CameraMorph.carouselTarget(2, 3, true))
        assertEquals(-1, CameraMorph.carouselTarget(0, 3, false))
        assertEquals(-1, CameraMorph.carouselTarget(0, 1, true))
        assertEquals(1, CameraMorph.carouselTarget(2, 3, false))
    }
}
