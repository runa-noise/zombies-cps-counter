package kr.runanoise.zombiescpscounter

enum class DetectedButton(val value: Int) {
    RMB(1), LMB(0);

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.name == text } ?: RMB
        val arrays get() = entries.map { it.name }.toTypedArray()
    }
}