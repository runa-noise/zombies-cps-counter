package kr.runanoise.zombiescpscounter.features

import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.hudeditor.HudManager
import kr.runanoise.zombiescpscounter.key
import net.minecraftforge.client.event.RenderGameOverlayEvent
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent
import org.lwjgl.input.Mouse

object MouseIndicator {
    fun init() {
        MinecraftForge.EVENT_BUS.register(this)
    }

    @SubscribeEvent
    fun onRender(@Suppress("unused") event: RenderGameOverlayEvent.Text) {
        if (!ZccConfig.showMouseIndicator) return
        val text = if (Mouse.isButtonDown(key)) "§aKey pressed" else "§cKey released"
        fr.drawStringWithShadow(text, HudManager.getMouseIndicatorX(text), HudManager.getMouseIndicatorY(), 0xFFFFFF)
    }
}