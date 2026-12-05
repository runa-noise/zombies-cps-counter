package kr.runanoise.zombiescpscounter

import kr.runanoise.zombiescpscounter.config.ZccConfig
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.ScaledResolution
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent
import net.minecraftforge.fml.common.gameevent.TickEvent

object Tools {
    fun init() {
        key = ZccConfig.detectedButton.value
    }
}

const val SECOND = 1000000000L

val mc get() = Minecraft.getMinecraft()!!
val fr get() = mc.fontRendererObj!!
var key = 1

fun getX() = ScaledResolution(mc).scaledWidth
fun getY() = ScaledResolution(mc).scaledHeight

class Counter {
    private val times = ArrayDeque<Long>()

    @Synchronized
    fun add(t: Long) = times.addLast(t)

    @Synchronized
    operator fun plusAssign(t: Long) = times.addLast(t)

    @Synchronized
    fun count(now: Long): Int {
        while (times.isNotEmpty() && now - times.first() > SECOND) times.removeFirst()
        return times.size
    }
}

class DelayedTask(private var tick: Int = 2, private val block: () -> Unit) {
    init {
        MinecraftForge.EVENT_BUS.register(this)
    }

    @SubscribeEvent
    fun onClientTick(event: TickEvent.ClientTickEvent) {
        if (event.phase != TickEvent.Phase.END) return
        if (tick <= 0) {
            MinecraftForge.EVENT_BUS.unregister(this)
            block()
        }
        tick--
    }
}