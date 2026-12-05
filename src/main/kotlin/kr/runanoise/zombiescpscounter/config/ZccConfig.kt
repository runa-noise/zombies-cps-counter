package kr.runanoise.zombiescpscounter.config

import kr.runanoise.zombiescpscounter.DetectedButton
import kr.runanoise.zombiescpscounter.MODID
import net.minecraftforge.common.config.ConfigElement
import net.minecraftforge.common.config.Configuration
import net.minecraftforge.common.config.Property
import net.minecraftforge.fml.client.config.IConfigElement
import net.minecraftforge.fml.client.event.ConfigChangedEvent
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent

object ZccConfig {
    lateinit var config: Configuration
    private val options = mutableMapOf<String, IConfigElement>()
    val hud = HudConfig()

    var detectedButton = DetectedButton.LMB
    var showClickTimeline = true
    var showMouseIndicator = true
    var showDualCpsCounter = true
    var showClickStats = true

    fun init(config: Configuration) {
        this.config = config
        config.load()
        sync()
    }

    fun sync() {
        detectedButton = DetectedButton.fromText(addOption(config.get("General", "Detected Button", DetectedButton.RMB.name, "A key that this mod detects (Restart required)", DetectedButton.arrays)).string)
        showClickTimeline = addOption(config.get("General", "Show Click Timeline", true, "Whether to show the click timeline")).boolean
        showMouseIndicator = addOption(config.get("General", "Show Mouse Indicator", true, "Whether to show the mouse indicator")).boolean
        showDualCpsCounter = addOption(config.get("General", "Show Dual CPS Counter", true, "Whether to show the dual CPS counter")).boolean
        showClickStats = addOption(config.get("General", "Show Click Stats", true, "Whether to show the click stats")).boolean

        hud.clickTimelineX = config.get("HUD", "Click Timeline X", -1.0).double
        hud.clickTimelineY = config.get("HUD", "Click Timeline Y", -1.0).double
        hud.mouseIndicatorX = config.get("HUD", "Mouse Indicator X", -1.0).double
        hud.mouseIndicatorY = config.get("HUD", "Mouse Indicator Y", -1.0).double
        hud.dualCpsCounterX = config.get("HUD", "Dual CPS Counter X", -1.0).double
        hud.dualCpsCounterY = config.get("HUD", "Dual CPS Counter Y", -1.0).double
        hud.clickStatsX = config.get("HUD", "Click Stats X", -1.0).double
        hud.clickStatsY = config.get("HUD", "Click Stats Y", -1.0).double
    }

    private fun addOption(prop: Property): Property {
        options[prop.name] = ConfigElement(prop)
        return prop
    }

    fun save() {
        config.save()
        sync()
    }

    @SubscribeEvent
    fun onConfigChanged(event: ConfigChangedEvent.OnConfigChangedEvent) {
        if (event.modID == MODID) save()
    }

    fun getElements() = options.values.toList()

    class HudConfig {
        var clickTimelineX = -1.0
        var clickTimelineY = -1.0

        var mouseIndicatorX = -1.0
        var mouseIndicatorY = -1.0

        var dualCpsCounterX = -1.0
        var dualCpsCounterY = -1.0

        var clickStatsX = -1.0
        var clickStatsY = -1.0

        fun save() {
            config.get("HUD", "Click Timeline X", -1.0).set(clickTimelineX)
            config.get("HUD", "Click Timeline Y", -1.0).set(clickTimelineY)
            config.get("HUD", "Mouse Indicator X", -1.0).set(mouseIndicatorX)
            config.get("HUD", "Mouse Indicator Y", -1.0).set(mouseIndicatorY)
            config.get("HUD", "Dual CPS Counter X", -1.0).set(dualCpsCounterX)
            config.get("HUD", "Dual CPS Counter Y", -1.0).set(dualCpsCounterY)
            config.get("HUD", "Click Stats X", -1.0).set(clickStatsX)
            config.get("HUD", "Click Stats Y", -1.0).set(clickStatsY)
            config.save()
        }
    }
}
