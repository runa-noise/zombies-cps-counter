package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.getX
import kr.runanoise.zombiescpscounter.getY
import net.minecraft.client.gui.Gui

class HudElement(
    val contexts: List<String>,
    var x: Double,
    var y: Double,
    val width: Int,
    val height: Int,
    val defaultX: Int,
    val defaultY: Int,
    private val noText: Boolean = false
) {
    val abstractX get() = if (x < 0) defaultX else (x * getX()).toInt()
    val abstractY get() = if (y < 0) defaultY else (y * getY()).toInt()

    val centerX get() = abstractX + width / 2
    val centerY get() = abstractY + height / 2

    fun isMouseOver(mouseX: Int, mouseY: Int) = mouseX in abstractX..abstractX + width && mouseY in abstractY..abstractY + height

    fun render(isSelected: Boolean = false) {
        if (noText) {
            fr.drawStringWithShadow("|", abstractX.toFloat(), centerY - 4.5f, 0xffffff)
            fr.drawStringWithShadow("|", (abstractX + width - fr.getStringWidth("|")).toFloat(), centerY - 4.5f, 0xffffff)
            fr.drawStringWithShadow("-", (centerX - fr.getStringWidth("-") / 2).toFloat(), abstractY.toFloat(), 0xffffff)
            fr.drawStringWithShadow("-", (centerX - fr.getStringWidth("-") / 2).toFloat(), (abstractY + height - fr.FONT_HEIGHT).toFloat(), 0xffffff)
        } else if (centerX <= getX() / 2) contexts.forEachIndexed { i, text ->
            fr.drawStringWithShadow(text, abstractX.toFloat(), (abstractY + fr.FONT_HEIGHT * i).toFloat(), 0xffffff)
        } else contexts.forEachIndexed { i, text ->
            fr.drawStringWithShadow(text, (abstractX + width - fr.getStringWidth(text)).toFloat(), (abstractY + fr.FONT_HEIGHT * i).toFloat(), 0xffffff)
        }

        val color = if (isSelected) 0x80FFFFFF.toInt() else 0x20FFFFFF.toInt()
        Gui.drawRect(abstractX, abstractY, abstractX + width, abstractY + height, color)
    }

    fun reset() {
        x = -1.0
        y = -1.0
    }
}