package Template.Mixins

import net.minecraft.client.renderer.LevelRenderer
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo
import Template.Render.Gizmos

@Mixin(LevelRenderer::class)
abstract class LevelRendererMixin {
    @Inject(method = ["submitFeatures"], at = [At("HEAD")])
    private fun `template$emitGizmos`(ci: CallbackInfo) {
        Gizmos.renderWorld()
    }
}
