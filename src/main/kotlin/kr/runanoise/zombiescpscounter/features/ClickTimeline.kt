package kr.runanoise.zombiescpscounter.features

import kr.runanoise.zombiescpscounter.SECOND
import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.hudeditor.HudManager
import kr.runanoise.zombiescpscounter.key
import net.minecraft.client.gui.Gui
import net.minecraftforge.client.event.MouseEvent
import net.minecraftforge.client.event.RenderGameOverlayEvent
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.fml.common.eventhandler.EventPriority
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent
import org.lwjgl.input.Mouse
import kotlin.math.max
import kotlin.math.min

object ClickTimeline {
    fun init() {
        MinecraftForge.EVENT_BUS.register(this)
    }

    private val presses = ArrayDeque<LongArray>()
    private var offset = Long.MAX_VALUE

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    fun onMouse(event: MouseEvent) {
        if (event.button != key) return
        val t = Mouse.getEventNanoseconds()
        offset = min(offset, System.nanoTime() - t)

        val last = presses.lastOrNull()
        val open = last != null && last[1] < 0

        if (event.buttonstate) {
            if (open) last[1] = t
            presses.addLast(longArrayOf(t, -1))
        } else if (open) last[1] = t
    }

    @SubscribeEvent
    fun onRender(@Suppress("unused") event: RenderGameOverlayEvent.Text) {
        if (!ZccConfig.showClickTimeline) return
        if (offset == Long.MAX_VALUE) return
        val now = System.nanoTime() - offset

        val last = presses.lastOrNull()
        if (last != null && last[1] < 0 && !Mouse.isButtonDown(key)) last[1] = now

        val iterator = presses.iterator()
        while (iterator.hasNext()) {
            val p = iterator.next()
            if (p[1] >= 0 && now - p[1] > SECOND) iterator.remove()
        }

        val x = HudManager.getClickTimelineX()
        val y = HudManager.getClickTimelineY()
        val width = 200
        Gui.drawRect(x, y, x + width, y + 10, 0x80000000.toInt())
        for (p in presses) {
            val end = if (p[1] < 0) now else p[1]
            var x1 = x + width - (min(now - p[0], SECOND) * width / SECOND).toInt()
            val x2 = x + width - (max(now - end, 0) * width / SECOND).toInt()
            x1 = max(x, min(x1, x + width - 1))
            Gui.drawRect(x1, y, max(x2, x1 + 1), y + 10, 0xFFFFFFFF.toInt())
        }
    }
}