package kr.runanoise.zombiescpscounter

import kr.runanoise.zombiescpscounter.config.ZccConfig
import kr.runanoise.zombiescpscounter.features.ClickStats
import kr.runanoise.zombiescpscounter.features.ClickTimeline
import kr.runanoise.zombiescpscounter.features.DualCpsCounter
import kr.runanoise.zombiescpscounter.features.MouseIndicator
import kr.runanoise.zombiescpscounter.hudeditor.HudManager
import net.minecraftforge.client.ClientCommandHandler
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.common.config.Configuration
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.common.event.FMLInitializationEvent
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent

const val MODID = "zombiescpscounter"
const val NAME = "Zombies CPS Counter"
const val VERSION = "1.1.0"

@Mod(modid = MODID, name = NAME, version = VERSION, guiFactory = "kr.runanoise.zombiescpscounter.config.ZccGuiFactory", clientSideOnly = true)
class ZombiesCpsCounter {

    @Mod.EventHandler
    fun preInit(event: FMLPreInitializationEvent) {
        ZccConfig.init(Configuration(event.suggestedConfigurationFile))
        Tools.init()
    }

    @Mod.EventHandler
    fun init(@Suppress("unused") event: FMLInitializationEvent) {
        MinecraftForge.EVENT_BUS.register(ZccConfig)
        ClickTimeline.init()
        MouseIndicator.init()
        DualCpsCounter.init()
        ClickStats.init()

        ClientCommandHandler.instance.registerCommand(ZccCommand)
    }

    @Mod.EventHandler
    fun postInit(@Suppress("unused") event: FMLInitializationEvent) {
        HudManager.reload()
        println("Zombies CPS Counter v$VERSION is loaded.")
    }
}
