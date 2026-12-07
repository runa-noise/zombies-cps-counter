package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.getX

object HudUtils {
    fun getClickTimelineX() = GuiHudEditor.hudElements[0].let {
        if (it.x < 0) it.absoluteX
        else it.absoluteX
    }
    fun getClickTimelineY() = GuiHudEditor.hudElements[0].absoluteY

    fun getMouseIndicatorX(text: String) = GuiHudEditor.hudElements[1].let {
        if (it.x < 0) it.absoluteX.toFloat()
        else if (it.centerX <= getX() / 2) it.absoluteX.toFloat()
        else (it.absoluteX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getMouseIndicatorY() = GuiHudEditor.hudElements[1].absoluteY.toFloat()

    fun getDualCpsCounterX(text: String) = GuiHudEditor.hudElements[2].let {
        if (it.x < 0) it.absoluteX.toFloat()
        else if (it.centerX <= getX() / 2) it.absoluteX.toFloat()
        else (it.absoluteX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getDualCpsCounterY() = GuiHudEditor.hudElements[2].absoluteY.toFloat()

    fun getClickStatsX(text: String) = GuiHudEditor.hudElements[3].let {
        if (it.x < 0) it.absoluteX.toFloat()
        else if (it.centerX <= getX() / 2) it.absoluteX.toFloat()
        else (it.absoluteX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getClickStatsY() = GuiHudEditor.hudElements[3].absoluteY.toFloat()
}