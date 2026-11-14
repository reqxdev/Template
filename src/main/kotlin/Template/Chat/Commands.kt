package Template.Chat

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback
import net.fabricmc.fabric.api.client.command.v2.ClientCommands
import Template.Template

object Commands {
    @JvmStatic fun register() {
        ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ ->
            dispatcher.register(ClientCommands.literal(Template.MOD_ID).executes { 1 })
        }
    }
}
