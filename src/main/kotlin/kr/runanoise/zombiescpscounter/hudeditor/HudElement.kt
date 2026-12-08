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
    val absoluteX get() = if (x < 0) defaultX else (x * getX()).toInt()
    val absoluteY get() = if (y < 0) defaultY else (y * getY()).toInt()

    val centerX get() = absoluteX + width / 2
    val centerY get() = absoluteY + height / 2

    fun isMouseHover(mouseX: Int, mouseY: Int) = mouseX in absoluteX..absoluteX + width && mouseY in absoluteY..absoluteY + height

    fun render(isSelected: Boolean = false) {
        if (noText) {
            fr.drawStringWithShadow("|", absoluteX.toFloat(), centerY - 4.5f, 0xffffff)
            fr.drawStringWithShadow("|", (absoluteX + width - fr.getStringWidth("|")).toFloat(), centerY - 4.5f, 0xffffff)
            fr.drawStringWithShadow("-", (centerX - fr.getStringWidth("-") / 2).toFloat(), absoluteY.toFloat(), 0xffffff)
            fr.drawStringWithShadow("-", (centerX - fr.getStringWidth("-") / 2).toFloat(), (absoluteY + height - fr.FONT_HEIGHT).toFloat(), 0xffffff)
        } else if (centerX <= getX() / 2) contexts.forEachIndexed { i, text ->
            fr.drawStringWithShadow(text, absoluteX.toFloat(), (absoluteY + fr.FONT_HEIGHT * i).toFloat(), 0xffffff)
        } else contexts.forEachIndexed { i, text ->
            fr.drawStringWithShadow(text, (absoluteX + width - fr.getStringWidth(text)).toFloat(), (absoluteY + fr.FONT_HEIGHT * i).toFloat(), 0xffffff)
        }

        val color = if (isSelected) 0x80FFFFFF.toInt() else 0x20FFFFFF.toInt()
        Gui.drawRect(absoluteX, absoluteY, absoluteX + width, absoluteY + height, color)
    }

    fun reset() {
        x = -1.0
        y = -1.0
    }
}