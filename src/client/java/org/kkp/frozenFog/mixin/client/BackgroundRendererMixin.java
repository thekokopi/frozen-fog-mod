package org.kkp.frozenFog.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class BackgroundRendererMixin {

    @Inject(method = "setupFog", at = @At("RETURN"))
    private void frozenFog$thickenFog(CallbackInfoReturnable<FogData> cir) {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.level == null) return;

        int renderDistance = client.options.renderDistance().get();
        if (renderDistance <= 3) {
            FogData fogData = cir.getReturnValue();
            if (fogData != null) {
                fogData.renderDistanceStart = 0.0f;
                fogData.renderDistanceEnd = fogData.renderDistanceEnd * 0.6f;

                // blend fog color 70% towards white
                float w = 0.6f;
                fogData.color.x = fogData.color.x * (1 - w) + w;
                fogData.color.y = fogData.color.y * (1 - w) + w;
                fogData.color.z = fogData.color.z * (1 - w) + w;
            }
        }
    }
}
