package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.getX

object HudUtils {
    fun getClickTimelineX() = GuiHudEditor.hudElements[0].let {
        if (it.x < 0) it.abstractX
        else it.abstractX
    }
    fun getClickTimelineY() = GuiHudEditor.hudElements[0].abstractY

    fun getMouseIndicatorX(text: String) = GuiHudEditor.hudElements[1].let {
        if (it.x < 0) it.abstractX.toFloat()
        else if (it.centerX <= getX() / 2) it.abstractX.toFloat()
        else (it.abstractX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getMouseIndicatorY() = GuiHudEditor.hudElements[1].abstractY.toFloat()

    fun getDualCpsCounterX(text: String) = GuiHudEditor.hudElements[2].let {
        if (it.x < 0) it.abstractX.toFloat()
        else if (it.centerX <= getX() / 2) it.abstractX.toFloat()
        else (it.abstractX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getDualCpsCounterY() = GuiHudEditor.hudElements[2].abstractY.toFloat()

    fun getClickStatsX(text: String) = GuiHudEditor.hudElements[3].let {
        if (it.x < 0) it.abstractX.toFloat()
        else if (it.centerX <= getX() / 2) it.abstractX.toFloat()
        else (it.abstractX + it.width - fr.getStringWidth(text)).toFloat()
    }
    fun getClickStatsY() = GuiHudEditor.hudElements[3].abstractY.toFloat()
}