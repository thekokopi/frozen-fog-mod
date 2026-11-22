package org.kkp.frozenFog.mixin.client;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.kkp.frozenFog.FrozenFog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class FogRendererMixin {

    /*
     * GameRenderer passes Options#getEffectiveRenderDistance() as renderDistance, i.e.
     * min(client render distance, server view distance). On a server with a low view distance
     * the fog kicks in even if the player's own setting is high.
     */
    @Inject(method = "setupFog", at = @At("RETURN"))
    private void frozenFog$thickenFog(Camera camera, int renderDistance, DeltaTracker deltaTracker,
                                      float darkening, ClientLevel level,
                                      CallbackInfoReturnable<FogData> cir) {
        if (level == null || !FrozenFog.shouldApply(renderDistance)) return;

        FogData fog = cir.getReturnValue();
        if (fog != null) {
            FrozenFog.apply(fog);
        }
    }
}
