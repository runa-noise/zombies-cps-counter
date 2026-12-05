package kr.runanoise.zombiescpscounter

import kr.runanoise.zombiescpscounter.hudeditor.GuiHudEditor
import net.minecraft.command.CommandBase
import net.minecraft.command.ICommandSender

object ZccCommand: CommandBase() {
    override fun getCommandName() = "zcc"
    override fun getCommandUsage(sender: ICommandSender?) = "/zcc"

    override fun processCommand(sender: ICommandSender, args: Array<String>) {
        if (sender != mc.thePlayer) return
        DelayedTask { mc.displayGuiScreen(GuiHudEditor) }
    }

    override fun getRequiredPermissionLevel() = 0
}