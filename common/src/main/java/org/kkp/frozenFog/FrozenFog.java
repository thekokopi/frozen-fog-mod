package org.kkp.frozenFog;

import net.minecraft.client.renderer.fog.FogData;

/**
 * Loader-independent logic. Fabric, NeoForge and Forge only bootstrap the mod;
 * all the work happens in {@link org.kkp.frozenFog.mixin.client.FogRendererMixin}.
 */
public final class FrozenFog {
    public static final String MOD_ID = "frozen_fog";

    /** Fog is thickened when the effective render distance (in chunks) is at or below this value. */
    public static final int MAX_RENDER_DISTANCE = 3;
    /** Fraction of the vanilla fog end distance that stays visible. */
    public static final float FOG_END_FACTOR = 0.6f;
    /** How strongly the fog colour is pulled towards white (0..1). */
    public static final float WHITENESS = 0.6f;

    private FrozenFog() {
    }

    /**
     * @param effectiveRenderDistance {@code Options#getEffectiveRenderDistance()}: the smaller of the
     *                                client's render distance and the server's view distance
     */
    public static boolean shouldApply(int effectiveRenderDistance) {
        return effectiveRenderDistance <= MAX_RENDER_DISTANCE;
    }

    public static void apply(FogData fog) {
        fog.renderDistanceStart = 0.0f;
        fog.renderDistanceEnd *= FOG_END_FACTOR;

        float w = WHITENESS;
        fog.color.x = fog.color.x * (1 - w) + w;
        fog.color.y = fog.color.y * (1 - w) + w;
        fog.color.z = fog.color.z * (1 - w) + w;
    }
}
