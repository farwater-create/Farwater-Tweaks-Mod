package net.spudacious5705.farwatertweaks.mixin;

import net.minecraft.world.entity.monster.Ghast;
import net.spudacious5705.farwatertweaks.DespawnRangeModifier;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Ghast.class)
public abstract class GhastDespawnSkip implements DespawnRangeModifier {
    @Override
    public boolean farwatertweaks$ignoreReducedDespawn() {
        return true;
    }
}
