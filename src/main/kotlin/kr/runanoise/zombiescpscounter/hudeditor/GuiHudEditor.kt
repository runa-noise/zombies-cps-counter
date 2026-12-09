package kr.runanoise.zombiescpscounter.hudeditor

import kr.runanoise.zombiescpscounter.getX
import kr.runanoise.zombiescpscounter.getY
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiButton
import net.minecraft.client.gui.GuiScreen
import org.lwjgl.input.Keyboard

object GuiHudEditor: GuiScreen() {
    private const val SNAP = 3

    private var selected: HudElement? = null
    private var dragging: HudElement? = null
    private var dragOffsetX = 0
    private var dragOffsetY = 0

    private lateinit var resetButton: GuiButton
    private lateinit var anchorButton: GuiButton

    fun open() {
        HudManager.startEditing()
        Minecraft.getMinecraft().displayGuiScreen(this)
    }

    override fun initGui() {
        Keyboard.enableRepeatEvents(true)

        val x = getX() / 2 - 40
        buttonList.add(GuiButton(0, x - 85, getY() - 25, 80, 20, "Reset All").apply { resetButton = this })
        buttonList.add(GuiButton(1, x, getY() - 25, 80, 20, "Cancel"))
        buttonList.add(GuiButton(2, x + 85, getY() - 25, 80, 20, "Done"))
        buttonList.add(GuiButton(3, x - 85, getY() - 50, 250, 20, "").apply { anchorButton = this })
        updateButtons()
    }

    private fun updateButtons() {
        val s = selected
        anchorButton.visible = s != null
        s?.let { anchorButton.displayString = "Anchor: ${it.anchor.label}" }
        resetButton.displayString = if (s != null) "Reset Item" else "Reset All"
    }

    private fun elementAt(mouseX: Int, mouseY: Int) = HudManager.editing.asReversed().firstOrNull { it.isMouseHover(mouseX, mouseY) }

    override fun drawScreen(mouseX: Int, mouseY: Int, partialTicks: Float) {
        drawDefaultBackground()
        updateButtons()

        val hovered = dragging ?: elementAt(mouseX, mouseY)
        HudManager.editing.filter { it != selected }.forEach { it.render(false, it == hovered) }
        selected?.let { it.render(true, it == hovered) }

        drawCenteredString(fontRendererObj, "Click: select / Drag: move / Arrow keys: 1px", getX() / 2, getY() - 62, 0xffffff)

        super.drawScreen(mouseX, mouseY, partialTicks)
    }

    override fun mouseClicked(mouseX: Int, mouseY: Int, mouseButton: Int) {
        super.mouseClicked(mouseX, mouseY, mouseButton)
        if (mouseButton != 0) return
        if (buttonList.any { it.mousePressed(mc, mouseX, mouseY) }) return

        val hit = elementAt(mouseX, mouseY)
        selected = hit
        dragging = hit
        if (hit != null) {
            dragOffsetX = mouseX - hit.absoluteX
            dragOffsetY = mouseY - hit.absoluteY
        }
        updateButtons()
    }

    override fun mouseClickMove(mouseX: Int, mouseY: Int, clickedMouseButton: Int, timeSinceLastClick: Long) {
        super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)
        dragging?.moveTo(mouseX - dragOffsetX, mouseY - dragOffsetY, SNAP)
    }

    override fun mouseReleased(mouseX: Int, mouseY: Int, state: Int) {
        super.mouseReleased(mouseX, mouseY, state)
        if (state == 0) dragging = null
    }

    override fun keyTyped(typedChar: Char, keyCode: Int) {
        selected?.let {
            val dx = when (keyCode) {
                Keyboard.KEY_LEFT -> -1
                Keyboard.KEY_RIGHT -> 1
                else -> 0
            }
            val dy = when (keyCode) {
                Keyboard.KEY_UP -> -1
                Keyboard.KEY_DOWN -> 1
                else -> 0
            }
            if (dx != 0 || dy != 0) {
                it.moveTo(it.absoluteX + dx, it.absoluteY + dy)
                return
            }
        }
        if (keyCode == Keyboard.KEY_RETURN) {
            HudManager.save()
            mc.displayGuiScreen(null)
        }
        super.keyTyped(typedChar, keyCode)
    }

    override fun actionPerformed(button: GuiButton) {
        when (button.id) {
            0 -> {
                val s = selected
                if (s != null) s.reset()
                else HudManager.reset()
            }
            1 -> mc.displayGuiScreen(null)
            2 -> {
                HudManager.save()
                mc.displayGuiScreen(null)
            }
            3 -> selected?.let { it.anchor = it.anchor.next() }
        }
    }

    override fun onGuiClosed() {
        Keyboard.enableRepeatEvents(false)
        selected = null
        dragging = null
    }
}