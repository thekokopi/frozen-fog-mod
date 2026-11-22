package org.kkp.frozenFog.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import org.kkp.frozenFog.FrozenFog;

@Mod(value = FrozenFog.MOD_ID, dist = Dist.CLIENT)
public class FrozenFogNeoForge {
    public FrozenFogNeoForge() {
        // Everything is done by the mixin in common.
    }
}
