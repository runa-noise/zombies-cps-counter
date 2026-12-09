package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.fr

object HudManager {
    private val hudElements = mutableListOf<HudElement>()
    var editing: List<HudElement> = emptyList()
        private set

    private fun create(): List<HudElement> {
        val h = ZccConfig.hud
        return listOf(
            HudElement(listOf(),
                h.clickTimeline.anchor, h.clickTimeline.x, ZccConfig.hud.clickTimeline.y,
                200, 10, 1, 1, true
            ),
            HudElement(
                listOf("§cKey released"),
                h.mouseIndicator.anchor, h.mouseIndicator.x, h.mouseIndicator.y,
                fr.getStringWidth("Key released"),
                fr.FONT_HEIGHT, 1, 15
            ),
            HudElement(
                listOf("Total CPS: 12", "Direct CPS: 12"),
                h.dualCpsCounter.anchor, h.dualCpsCounter.x, h.dualCpsCounter.y,
                fr.getStringWidth("Direct CPS: 12"), fr.FONT_HEIGHT * 2, 1, 28
            ),
            HudElement(
                listOf("Interval: 78.1±11.6ms CV 15% (n=12)", "Hold: 30.0±10.5ms CV 35% (n=12)"),
                h.clickStats.anchor, h.clickStats.x, h.clickStats.y,
                fr.getStringWidth("Interval: 78.1±11.6ms CV 15% (n=12)"), fr.FONT_HEIGHT * 2, 1, 50
            )
        )
    }

    fun reload() {
        hudElements.clear()
        hudElements += create()
    }

    fun startEditing() {
        editing = create()
    }

    fun reset() {
        editing.forEach { it.reset() }
    }

    fun save() {
        val h = ZccConfig.hud
        h.clickTimeline.set(editing[0])
        h.mouseIndicator.set(editing[1])
        h.dualCpsCounter.set(editing[2])
        h.clickStats.set(editing[3])
        h.save()
        reload()
    }

    fun getClickTimelineX() = hudElements[0].absoluteX
    fun getClickTimelineY() = hudElements[0].absoluteY

    fun getMouseIndicatorX(text: String) = hudElements[1].textX(text)
    fun getMouseIndicatorY(lines: Int = 1) = hudElements[1].textY(lines)

    fun getDualCpsCounterX(text: String) = hudElements[2].textX(text)
    fun getDualCpsCounterY(lines: Int = 1) = hudElements[2].textY(lines)

    fun getClickStatsX(text: String) = hudElements[3].textX(text)
    fun getClickStatsY(lines: Int = 1) = hudElements[3].textY(lines)
}