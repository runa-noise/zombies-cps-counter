package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.getX
import kr.runanoise.zombiescpscounter.getY
import net.minecraft.client.gui.GuiButton
import net.minecraft.client.gui.GuiScreen

object GuiHudEditor: GuiScreen() {
    internal val hudElements = mutableListOf(
        HudElement(listOf(), ZccConfig.hud.clickTimelineX, ZccConfig.hud.clickTimelineY, 200, 10, 1, 1, true),
        HudElement(listOf("§cKey released"), ZccConfig.hud.mouseIndicatorX, ZccConfig.hud.mouseIndicatorY, fr.getStringWidth("Key released"), fr.FONT_HEIGHT, 1, 15),
        HudElement(listOf("Total CPS: 12", "Direct CPS: 12"), ZccConfig.hud.dualCpsCounterX, ZccConfig.hud.dualCpsCounterY, fr.getStringWidth("Direct CPS: 12"), fr.FONT_HEIGHT * 2, 1, 28),
        HudElement(listOf("Interval: 78.1±11.6ms CV 15% (n=12)", "Hold: 30.0±10.5ms CV 35% (n=12)"), ZccConfig.hud.clickStatsX, ZccConfig.hud.clickStatsY, fr.getStringWidth("Interval: 78.1±11.6ms CV 15% (n=12)"), fr.FONT_HEIGHT * 2, 1, 50)
    )

    private var draggingElement: HudElement? = null

    private var dragOffsetX = 0
    private var dragOffsetY = 0

    override fun initGui() {
        buttonList.clear()

        val x = getX() / 2 - 40
        buttonList.add(GuiButton(0, x - 85, getY() - 25, 80, 20, "Reset"))
        buttonList.add(GuiButton(1, x, getY() - 25, 80, 20, "Cancel"))
        buttonList.add(GuiButton(2, x + 85, getY() - 25, 80, 20, "Done"))

        hudElements.clear()
        hudElements += HudElement(listOf(), ZccConfig.hud.clickTimelineX, ZccConfig.hud.clickTimelineY, 200, 10, 1, 1, true)
        hudElements += HudElement(listOf("§cKey released"), ZccConfig.hud.mouseIndicatorX, ZccConfig.hud.mouseIndicatorY, fr.getStringWidth("Key released"), fr.FONT_HEIGHT, 1, 15)
        hudElements += HudElement(listOf("Total CPS: 12", "Direct CPS: 12"), ZccConfig.hud.dualCpsCounterX, ZccConfig.hud.dualCpsCounterY, fr.getStringWidth("Direct CPS: 12"), fr.FONT_HEIGHT * 2, 1, 28)
        hudElements += HudElement(listOf("Interval: 78.1±11.6ms CV 15% (n=12)", "Hold: 30.0±10.5ms CV 35% (n=12)"), ZccConfig.hud.clickStatsX, ZccConfig.hud.clickStatsY, fr.getStringWidth("Interval: 78.1±11.6ms CV 15% (n=12)"), fr.FONT_HEIGHT * 2, 1, 50)
    }

    override fun drawScreen(mouseX: Int, mouseY: Int, partialTicks: Float) {
        drawDefaultBackground()

        var selected: HudElement? = null
        for (it in hudElements.asReversed()) if (it == draggingElement || (draggingElement == null && it.isMouseOver(mouseX, mouseY))) {
            selected = it
            break
        }

        hudElements.forEach { it.render(selected == it) }

        super.drawScreen(mouseX, mouseY, partialTicks)
    }

    override fun mouseClicked(mouseX: Int, mouseY: Int, mouseButton: Int) {
        super.mouseClicked(mouseX, mouseY, mouseButton)
        if (mouseButton != 0) return

        hudElements.asReversed().forEach {
            if (it.isMouseOver(mouseX, mouseY)) {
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
            0 -> hudElements.forEach { it.reset() }
            1 -> mc.displayGuiScreen(null)
            2 -> {
                ZccConfig.hud.clickTimelineX = hudElements[0].x
                ZccConfig.hud.clickTimelineY = hudElements[0].y
                ZccConfig.hud.mouseIndicatorX = hudElements[1].x
                ZccConfig.hud.mouseIndicatorY = hudElements[1].y
                ZccConfig.hud.dualCpsCounterX = hudElements[2].x
                ZccConfig.hud.dualCpsCounterY = hudElements[2].y
                ZccConfig.hud.clickStatsX = hudElements[3].x
                ZccConfig.hud.clickStatsY = hudElements[3].y
                ZccConfig.hud.save()
                mc.displayGuiScreen(null)
            }
        }
    }
}