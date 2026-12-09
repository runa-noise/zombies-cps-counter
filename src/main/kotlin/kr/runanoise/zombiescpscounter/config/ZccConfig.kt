package kr.runanoise.zombiescpscounter.config

import kr.runanoise.zombiescpscounter.DetectedButton
import kr.runanoise.zombiescpscounter.HudAnchor
import kr.runanoise.zombiescpscounter.MODID
import kr.runanoise.zombiescpscounter.hudeditor.HudElement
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

        hud.sync()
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
        val clickTimeline = Pos()
        val mouseIndicator = Pos()
        val dualCpsCounter = Pos()
        val clickStats = Pos()

        fun sync() {
            clickTimeline.sync("Click Timeline")
            mouseIndicator.sync("Mouse Indicator")
            dualCpsCounter.sync("Dual CPS Counter")
            clickStats.sync("Click Stats")
        }
        fun save() {
            clickTimeline.save("Click Timeline")
            mouseIndicator.save("Mouse Indicator")
            dualCpsCounter.save("Dual CPS Counter")
            clickStats.save("Click Stats")
            config.save()
        }

        data class Pos(var anchor: HudAnchor, var x: Double, var y: Double) {
            constructor(): this(HudAnchor.TOP_LEFT, -1.0, -1.0)

            fun sync(name: String) {
                anchor = HudAnchor.fromText(config.get("HUD", "$name Anchor", HudAnchor.TOP_LEFT.name).string)
                x = config.get("HUD", "$name X", -1.0).double
                y = config.get("HUD", "$name Y", -1.0).double
            }

            fun save(name: String) {
                config.get("HUD", "$name Anchor", HudAnchor.TOP_LEFT.name).set(anchor.name)
                config.get("HUD", "$name X", -1.0).set(x)
                config.get("HUD", "$name Y", -1.0).set(y)
            }

            fun set(hudElement: HudElement) {
                anchor = hudElement.anchor
                x = hudElement.x
                y = hudElement.y
            }
        }
    }
}
