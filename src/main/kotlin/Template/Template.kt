package Template

import net.fabricmc.api.ClientModInitializer
import net.minecraft.client.Minecraft
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.HitResult
import Template.Chat.Commands
import Template.Keybinds.Keybinds
import Template.Render.Gizmos
import Template.Render.GizmosColours

class Template : ClientModInitializer {
    override fun onInitializeClient() {
        Commands.register()
        Keybinds.register()
        Gizmos.RENDER.register {
            val hit = Minecraft.getInstance().hitResult
            if (Keybinds.testEnabled && hit is BlockHitResult && hit.type == HitResult.Type.BLOCK) {
                Gizmos.blockHighlight(hit.blockPos, GizmosColours.ETHERWARP)
            }
        }
    }

    companion object {
        const val MOD_ID = "template"
    }
}
