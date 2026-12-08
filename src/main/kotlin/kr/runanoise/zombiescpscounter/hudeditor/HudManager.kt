package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.getX

object HudManager {
    val hudElements = mutableListOf(
        HudElement(listOf(), ZccConfig.hud.clickTimelineX, ZccConfig.hud.clickTimelineY, 200, 10, 1, 1, true),
        HudElement(listOf("§cKey released"), ZccConfig.hud.mouseIndicatorX, ZccConfig.hud.mouseIndicatorY, fr.getStringWidth("Key released"), fr.FONT_HEIGHT, 1, 15),
        HudElement(listOf("Total CPS: 12", "Direct CPS: 12"), ZccConfig.hud.dualCpsCounterX, ZccConfig.hud.dualCpsCounterY, fr.getStringWidth("Direct CPS: 12"), fr.FONT_HEIGHT * 2, 1, 28),
        HudElement(listOf("Interval: 78.1±11.6ms CV 15% (n=12)", "Hold: 30.0±10.5ms CV 35% (n=12)"), ZccConfig.hud.clickStatsX, ZccConfig.hud.clickStatsY, fr.getStringWidth("Interval: 78.1±11.6ms CV 15% (n=12)"), fr.FONT_HEIGHT * 2, 1, 50)
    )

    fun reload() {
        hudElements.clear()
        hudElements += HudElement(listOf(), ZccConfig.hud.clickTimelineX, ZccConfig.hud.clickTimelineY, 200, 10, 1, 1, true)
        hudElements += HudElement(listOf("§cKey released"), ZccConfig.hud.mouseIndicatorX, ZccConfig.hud.mouseIndicatorY, fr.getStringWidth("Key released"), fr.FONT_HEIGHT, 1, 15)
        hudElements += HudElement(listOf("Total CPS: 12", "Direct CPS: 12"), ZccConfig.hud.dualCpsCounterX, ZccConfig.hud.dualCpsCounterY, fr.getStringWidth("Direct CPS: 12"), fr.FONT_HEIGHT * 2, 1, 28)
        hudElements += HudElement(listOf("Interval: 78.1±11.6ms CV 15% (n=12)", "Hold: 30.0±10.5ms CV 35% (n=12)"), ZccConfig.hud.clickStatsX, ZccConfig.hud.clickStatsY, fr.getStringWidth("Interval: 78.1±11.6ms CV 15% (n=12)"), fr.FONT_HEIGHT * 2, 1, 50)
    }

    fun reset() {
        hudElements.forEach { it.reset() }
    }

    fun save() {
        ZccConfig.hud.clickTimelineX = hudElements[0].x
        ZccConfig.hud.clickTimelineY = hudElements[0].y
        ZccConfig.hud.mouseIndicatorX = hudElements[1].x
        ZccConfig.hud.mouseIndicatorY = hudElements[1].y
        ZccConfig.hud.dualCpsCounterX = hudElements[2].x
        ZccConfig.hud.dualCpsCounterY = hudElements[2].y
        ZccConfig.hud.clickStatsX = hudElements[3].x
        ZccConfig.hud.clickStatsY = hudElements[3].y
        ZccConfig.hud.save()
    }

    fun getClickTimelineX() = hudElements[0].let {
        if (it.x < 0) it.absoluteX
        else it.absoluteX
    }
    fun getClickTimelineY() = hudElements[0].absoluteY

    fun getMouseIndicatorX(text: String) = hudElements[1].let {
        if (it.x < 0) it.absoluteX.toFloat()
        else if (it.centerX <= getX() / 2) it.absoluteX.toFloat()
        else (it.absoluteX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getMouseIndicatorY() = hudElements[1].absoluteY.toFloat()

    fun getDualCpsCounterX(text: String) = hudElements[2].let {
        if (it.x < 0) it.absoluteX.toFloat()
        else if (it.centerX <= getX() / 2) it.absoluteX.toFloat()
        else (it.absoluteX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getDualCpsCounterY() = hudElements[2].absoluteY.toFloat()

    fun getClickStatsX(text: String) = hudElements[3].let {
        if (it.x < 0) it.absoluteX.toFloat()
        else if (it.centerX <= getX() / 2) it.absoluteX.toFloat()
        else (it.absoluteX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getClickStatsY() = hudElements[3].absoluteY.toFloat()
}