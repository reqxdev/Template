package Template.Keybinds

import com.mojang.blaze3d.platform.InputConstants
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.minecraft.client.KeyMapping
import net.minecraft.resources.Identifier
import Template.Chat.Output
import Template.Template

object Keybinds {
    @JvmField var testEnabled = false
    @JvmField val CATEGORY = KeyMapping.Category(Identifier.fromNamespaceAndPath(Template.MOD_ID, Template.MOD_ID))
    @JvmField val TOGGLE_TEST = KeyMapping(
        "key.${Template.MOD_ID}.toggle_test", InputConstants.Type.KEYBOARD, InputConstants.UNKNOWN.value, CATEGORY
    )

    @JvmStatic fun register() {
        KeyMappingHelper.registerKeyMapping(TOGGLE_TEST)
        ClientTickEvents.END_CLIENT_TICK.register { client ->
            while (TOGGLE_TEST.consumeClick()) {
                testEnabled = !testEnabled
                Output.toggle(client, "Test", testEnabled)
            }
        }
    }
}
