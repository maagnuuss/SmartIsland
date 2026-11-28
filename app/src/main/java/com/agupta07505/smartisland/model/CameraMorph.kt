package com.agupta07505.smartisland.model

/** Portrait camera-centred exit and its exact reverse. Presence is 0 hidden, 1 fully visible. */
internal object CameraMorph {
    private const val ROUND_AT = 0.32f

    fun lerp(start: Float, end: Float, fraction: Float): Float =
        start + (end - start) * fraction.coerceIn(0f, 1f)

    fun dimension(full: Float, hole: Float, presence: Float): Float {
        val p = presence.coerceIn(0f, 1f)
        if (p <= 0.01f) return 0f
        val circle = minOf(full.coerceAtLeast(0f), hole)
        return if (p <= ROUND_AT) lerp(0f, circle, p / ROUND_AT)
        else lerp(circle, full, (p - ROUND_AT) / (1f - ROUND_AT))
    }

    fun radius(full: Float, height: Float, presence: Float): Float {
        if (presence <= ROUND_AT) return height / 2f
        return lerp(height / 2f, full, (presence - ROUND_AT) / (1f - ROUND_AT)).coerceIn(0f, height / 2f)
    }

    fun centreProgress(presence: Float): Float = ((presence - ROUND_AT) / (1f - ROUND_AT)).coerceIn(0f, 1f)

    fun shellAlpha(presence: Float): Float = (presence / 0.18f).coerceIn(0f, 1f)
    fun contentAlpha(presence: Float): Float = ((presence - 0.55f) / 0.45f).coerceIn(0f, 1f)

    /** No wrap: the next step past an end hides the pill without dismissing any activity. */
    fun carouselTarget(index: Int, count: Int, forward: Boolean): Int {
        if (count <= 0) return -1
        val next = index.coerceIn(0, count - 1) + if (forward) 1 else -1
        return if (next in 0 until count) next else -1
    }
}
