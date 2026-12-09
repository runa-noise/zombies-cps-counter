package kr.runanoise.zombiescpscounter

enum class DetectedButton(val value: Int) {
    RMB(1), LMB(0);

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.name == text } ?: RMB
        val arrays get() = entries.map { it.name }.toTypedArray()
    }
}

enum class HudAnchor(val right: Boolean, val bottom: Boolean, val label: String) {
    TOP_LEFT(false, false, "Top Left"),
    TOP_RIGHT(true, false, "Top Right"),
    BOTTOM_LEFT(false, true, "Bottom Left"),
    BOTTOM_RIGHT(true, true, "Bottom Right");

    fun next() = HudAnchor.entries[(ordinal + 1) % HudAnchor.entries.size]

    fun withRight(right: Boolean) = of(right, bottom)
    fun withBottom(bottom: Boolean) = of(right, bottom)

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.label == text } ?: TOP_LEFT
        fun of(right: Boolean, bottom: Boolean) = entries.firstOrNull { it.right == right && it.bottom == bottom } ?: TOP_LEFT
    }
}