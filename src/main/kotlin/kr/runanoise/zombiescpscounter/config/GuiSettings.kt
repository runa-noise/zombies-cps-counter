package kr.runanoise.zombiescpscounter.config

import kr.runanoise.zombiescpscounter.MODID
import kr.runanoise.zombiescpscounter.NAME
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiScreen
import net.minecraftforge.fml.client.IModGuiFactory
import net.minecraftforge.fml.client.config.GuiConfig

@Suppress("unused")
class ZccGuiFactory: IModGuiFactory {
    override fun initialize(minecraft: Minecraft?) = Unit
    override fun mainConfigGuiClass() = ZccGuiConfig::class.java
    override fun runtimeGuiCategories() = null
    override fun getHandlerFor(runtimeOptionCategoryElement: IModGuiFactory.RuntimeOptionCategoryElement?) = null
}
class ZccGuiConfig(parentScreen: GuiScreen): GuiConfig(parentScreen, ZccConfig.getElements(), MODID, false, false, "$NAME Configuration")