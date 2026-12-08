package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.getX
import kr.runanoise.zombiescpscounter.getY
import net.minecraft.client.gui.GuiButton
import net.minecraft.client.gui.GuiScreen

object GuiHudEditor: GuiScreen() {
    private var draggingElement: HudElement? = null

    private var dragOffsetX = 0
    private var dragOffsetY = 0

    override fun initGui() {
        buttonList.clear()

        val x = getX() / 2 - 40
        buttonList.add(GuiButton(0, x - 85, getY() - 25, 80, 20, "Reset"))
        buttonList.add(GuiButton(1, x, getY() - 25, 80, 20, "Cancel"))
        buttonList.add(GuiButton(2, x + 85, getY() - 25, 80, 20, "Done"))

        HudManager.reload()
    }

    override fun drawScreen(mouseX: Int, mouseY: Int, partialTicks: Float) {
        drawDefaultBackground()

        var selected: HudElement? = null
        for (it in HudManager.hudElements.asReversed()) if (it == draggingElement || (draggingElement == null && it.isMouseHover(mouseX, mouseY))) {
            selected = it
            break
        }

        HudManager.hudElements.forEach { it.render(selected == it) }

        super.drawScreen(mouseX, mouseY, partialTicks)
    }

    override fun mouseClicked(mouseX: Int, mouseY: Int, mouseButton: Int) {
        super.mouseClicked(mouseX, mouseY, mouseButton)
        if (mouseButton != 0) return

        HudManager.hudElements.asReversed().forEach {
            if (it.isMouseHover(mouseX, mouseY)) {
                draggingElement = it
                dragOffsetX = mouseX - it.absoluteX
                dragOffsetY = mouseY - it.absoluteY
                return
            }
        }
    }

    override fun mouseClickMove(mouseX: Int, mouseY: Int, clickedMouseButton: Int, timeSinceLastClick: Long) {
        super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)

        draggingElement?.let {
            it.x = (mouseX - dragOffsetX).coerceIn(0, getX() - it.width).toDouble() / getX()
            it.y = (mouseY - dragOffsetY).coerceIn(0, getY() - it.height).toDouble() / getY()
        }
    }

    override fun mouseReleased(mouseX: Int, mouseY: Int, state: Int) {
        super.mouseReleased(mouseX, mouseY, state)
        if (state == 0) draggingElement = null
    }

    override fun actionPerformed(button: GuiButton) {
        when (button.id) {
            0 -> HudManager.reset()
            1 -> mc.displayGuiScreen(null)
            2 -> {
                HudManager.save()
                mc.displayGuiScreen(null)
            }
        }
    }
}