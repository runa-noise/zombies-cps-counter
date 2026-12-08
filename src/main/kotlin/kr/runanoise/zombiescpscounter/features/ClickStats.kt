package kr.runanoise.zombiescpscounter.features

import kr.runanoise.zombiescpscounter.SECOND
import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.fr
import kr.runanoise.zombiescpscounter.hudeditor.HudManager
import kr.runanoise.zombiescpscounter.key
import net.minecraftforge.client.event.MouseEvent
import net.minecraftforge.client.event.RenderGameOverlayEvent
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.fml.common.eventhandler.EventPriority
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent
import org.lwjgl.input.Mouse
import java.util.ArrayDeque
import kotlin.math.min
import kotlin.math.sqrt

object ClickStats {
    private const val MIN_SAMPLES = 5

    private val intervals = ArrayDeque<Pair<Long, Double>>()
    private val holds = ArrayDeque<Pair<Long, Double>>()
    private var lastDown = -1L
    private var pressedAt = -1L
    private var offset = Long.MAX_VALUE

    fun init() {
        MinecraftForge.EVENT_BUS.register(this)
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    fun onMouse(event: MouseEvent) {
        if (event.button != key) return
        val t = Mouse.getEventNanoseconds()
        offset = min(offset, System.nanoTime() - t)

        if (event.buttonstate) {
            if (lastDown >= 0 && t - lastDown <= SECOND) intervals.addLast(Pair(t, (t - lastDown) / 1e6))
            lastDown = t
            pressedAt = t
        } else if (pressedAt >= 0) {
            if (t - pressedAt <= SECOND) holds.addLast(Pair(t, (t - pressedAt) / 1e6))
            pressedAt = -1
        }
    }

    private fun prune(samples: ArrayDeque<Pair<Long, Double>>, now: Long) {
        while (samples.isNotEmpty() && now - samples.peekFirst().first >= SECOND) samples.removeFirst()
    }

    private fun describe(name: String, samples: Collection<Pair<Long, Double>>): String {
        val n = samples.size
        if (n < MIN_SAMPLES) return "$name: - (n=$n)"

        val mean = samples.sumOf { it.second } / n
        val sd = sqrt(samples.sumOf { (it.second - mean) * (it.second - mean) } / (n - 1))
        val cv = if (mean > 0) String.format("%.0f%%", sd / mean * 100) else "-"

        return "$name: ${String.format("%.1f±%.1fms", mean, sd)} CV $cv (n=$n)"
    }

    @SubscribeEvent
    fun onRender(@Suppress("unused") event: RenderGameOverlayEvent.Text) {
        if (!ZccConfig.showClickStats) return
        if (offset != Long.MAX_VALUE) {
            val now = System.nanoTime() - offset
            prune(intervals, now)
            prune(holds, now)
        }
        val interval = describe("Interval", intervals)
        val hold = describe("Hold", holds)

        fr.drawStringWithShadow(interval, HudManager.getClickStatsX(interval), HudManager.getClickStatsY(), 0xFFFFFF)
        fr.drawStringWithShadow(hold, HudManager.getClickStatsX(hold), HudManager.getClickStatsY() + fr.FONT_HEIGHT, 0xFFFFFF)
    }
}