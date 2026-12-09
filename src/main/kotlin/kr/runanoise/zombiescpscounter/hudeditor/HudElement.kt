package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.HudAnchor
import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.getX
import kr.runanoise.zombiescpscounter.getY
import net.minecraft.client.gui.Gui
import kotlin.math.roundToInt

class HudElement(
    val contexts: List<String>,
    anchor: HudAnchor,
    var x: Double,
    var y: Double,
    val width: Int,
    val height: Int,
    val defaultX: Int,
    val defaultY: Int,
    private val noText: Boolean = false
) {
    var anchor = anchor
        set(value) {
            if (x < 0 && y < 0) {
                field = value
                return
            }
            val l = absoluteX
            val t = absoluteY
            field = value
            place(l, t)
        }

    private val maxLeft get() = maxOf(getX() - width, 0)
    private val maxTop get() = maxOf(getY() - height, 0)

    val absoluteX
        get() = if (x < 0) defaultX
        else ((if (anchor.right) 1.0 - x else x) * maxLeft).roundToInt().coerceIn(0, maxLeft)
    val absoluteY
        get() = if (y < 0) defaultY
        else ((if (anchor.bottom) 1.0 - y else y) * maxTop).roundToInt().coerceIn(0, maxTop)

    val centerX get() = absoluteX + width / 2
    val centerY get() = absoluteY + height / 2

    fun isMouseHover(mouseX: Int, mouseY: Int) =
        mouseX in absoluteX..<absoluteX + width && mouseY in absoluteY..<absoluteY + height

    fun moveTo(left: Int, top: Int, snap: Int = 0) {
        var l = left.coerceIn(0, maxLeft)
        var t = top.coerceIn(0, maxTop)

        if (l <= snap) l = 0 else if (maxLeft - l <= snap) l = maxLeft
        if (t <= snap) t = 0 else if (maxTop - t <= snap) t = maxTop

        if (l == 0) anchor = anchor.withRight(false) else if (l == maxLeft) anchor = anchor.withRight(true)
        if (t == 0) anchor = anchor.withBottom(false) else if (t == maxTop) anchor = anchor.withBottom(true)

        place(l, t)
    }

    private fun place(left: Int, top: Int) {
        x = if (maxLeft == 0) 0.0 else (if (anchor.right) maxLeft - left else left).toDouble() / maxLeft
        y = if (maxTop == 0) 0.0 else (if (anchor.bottom) maxTop - top else top).toDouble() / maxTop
    }

    fun reset() {
        x = -1.0
        y = -1.0
        anchor = HudAnchor.TOP_LEFT
    }

    fun textX(text: String) = (if (anchor.right) absoluteX + width - fr.getStringWidth(text) else absoluteX).toFloat()
    fun textY(lineCount: Int) = (if (anchor.bottom) absoluteY + height - fr.FONT_HEIGHT * lineCount else absoluteY).toFloat()


    fun render(isSelected: Boolean, isHovered: Boolean) {
        if (noText) {
            fr.drawStringWithShadow("|", absoluteX.toFloat(), centerY - 4.5f, 0xffffff)
            fr.drawStringWithShadow("|", (absoluteX + width - fr.getStringWidth("|")).toFloat(), centerY - 4.5f, 0xffffff)
            fr.drawStringWithShadow("-", (centerX - fr.getStringWidth("-") / 2).toFloat(), absoluteY.toFloat(), 0xffffff)
            fr.drawStringWithShadow("-", (centerX - fr.getStringWidth("-") / 2).toFloat(), (absoluteY + height - fr.FONT_HEIGHT).toFloat(), 0xffffff)
        } else contexts.forEachIndexed { i, text -> fr.drawStringWithShadow(text, textX(text), textY(contexts.size) + fr.FONT_HEIGHT * i, 0xffffff) }

        val fill = when {
            isSelected -> 0x50ffffff
            isHovered -> 0x40ffffff
            else -> 0x20ffffff
        }
        Gui.drawRect(absoluteX, absoluteY, absoluteX + width, absoluteY + height, fill)

        if (isSelected) {
            outline()
            val mx = if (anchor.right) absoluteX + width - 3 else absoluteX
            val my = if (anchor.bottom) absoluteY + height - 3 else absoluteY
            Gui.drawRect(mx, my, mx + 3, my + 3, 0xffff5555.toInt())
        }
    }

    private fun outline() {
        val l = absoluteX
        val t = absoluteY
        val r = l + width
        val b = t + height
        val color = 0xffffff55.toInt()
        Gui.drawRect(l, t, r, t + 1, color)
        Gui.drawRect(l, b - 1, r, b, color)
        Gui.drawRect(l, t, l + 1, b, color)
        Gui.drawRect(r - 1, t, r, b, color)
    }
}