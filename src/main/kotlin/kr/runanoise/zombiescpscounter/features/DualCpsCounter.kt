package kr.runanoise.zombiescpscounter.features

import com.sun.jna.Pointer
import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.WinDef.*
import com.sun.jna.platform.win32.WinUser.*
import kr.runanoise.zombiescpscounter.Counter
import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.hudeditor.HudManager
import kr.runanoise.zombiescpscounter.key
import net.minecraft.client.Minecraft
import net.minecraftforge.client.event.MouseEvent
import net.minecraftforge.client.event.RenderGameOverlayEvent
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.fml.common.eventhandler.EventPriority
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent
import net.minecraftforge.fml.common.gameevent.TickEvent
import org.lwjgl.input.Mouse
import org.lwjgl.opengl.Display
import kotlin.math.min

object DualCpsCounter {
    fun init() {
        MinecraftForge.EVENT_BUS.register(this)
        if (System.getProperty("os.name").startsWith("Windows")) {
            Thread(Hook(), "dualcps-hook").apply {
                isDaemon = true
                start()
            }
        }
    }

    private val total = Counter()
    private val direct = Counter()
    private var offset = Long.MAX_VALUE
    @Volatile
    private var counting = false
    @Volatile
    private var hookReady = false

    @SubscribeEvent
    fun onTick(@Suppress("unused") event: TickEvent.ClientTickEvent) {
        counting = Display.isActive() && Minecraft.getMinecraft().currentScreen == null
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    fun onMouse(event: MouseEvent) {
        if (event.button != key || !event.buttonstate) return
        val t = Mouse.getEventNanoseconds()
        if (total.count(if (offset == Long.MAX_VALUE) t else System.nanoTime() - offset) == 0) offset = Long.MAX_VALUE
        offset = min(offset, System.nanoTime() - t)
        total += t
    }

    @SubscribeEvent
    fun onRender(@Suppress("unused") event: RenderGameOverlayEvent.Text) {
        if (!ZccConfig.showDualCpsCounter) return
        val now = System.nanoTime()
        val total = if (offset == Long.MAX_VALUE) 0 else total.count(now - offset)
        val direct = if (hookReady) min(direct.count(now), total).toString() else "N/A"

        fr.drawStringWithShadow("Total CPS: $total", HudManager.getDualCpsCounterX("Total CPS: $total"), HudManager.getDualCpsCounterY(), 0xFFFFFF)
        fr.drawStringWithShadow("Direct CPS: $direct", HudManager.getDualCpsCounterX("Direct CPS: $direct"), HudManager.getDualCpsCounterY() + fr.FONT_HEIGHT, 0xFFFFFF)
    }

    interface MouseProc : HOOKPROC {
        fun callback(nCode: Int, wParam: WPARAM, info: Pointer): LRESULT?
    }

    private class Hook : Runnable {
        private var handle: HHOOK? = null

        private val proc: MouseProc = object : MouseProc {
            override fun callback(nCode: Int, wParam: WPARAM, info: Pointer): LRESULT? {
                val message = if (key == 0) 0x0201 else 0x0204
                if (nCode >= 0 && wParam.toInt() == message && counting) {
                    val flags = info.getInt(12)
                    if ((flags and 0x03) == 0) direct += System.nanoTime()
                }
                return User32.INSTANCE.CallNextHookEx(handle, nCode, wParam, LPARAM(Pointer.nativeValue(info)))
            }
        }

        override fun run() {
            handle = User32.INSTANCE.SetWindowsHookEx(14, proc, Kernel32.INSTANCE.GetModuleHandle(null), 0)
            if (handle == null) return
            hookReady = true
            try {
                val msg = MSG()
                @Suppress("ControlFlowWithEmptyBody")
                while (User32.INSTANCE.GetMessage(msg, null, 0, 0) > 0) {}
            } finally {
                hookReady = false
                User32.INSTANCE.UnhookWindowsHookEx(handle)
            }
        }
    }
}