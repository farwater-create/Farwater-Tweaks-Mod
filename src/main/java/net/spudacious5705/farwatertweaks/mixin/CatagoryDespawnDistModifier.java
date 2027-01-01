package net.spudacious5705.farwatertweaks.mixin;


import net.minecraft.world.entity.MobCategory;
import net.spudacious5705.farwatertweaks.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobCategory.class)
public abstract class CatagoryDespawnDistModifier {

    @Inject(method = "getDespawnDistance", at = @At("RETURN"), cancellable = true)
    private void customDistance(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(
                (int) (cir.getReturnValue() * Config.DESPAWN_DIST_MODIFIER)
        );
    }

    @Inject(method = "getMaxInstancesPerChunk", at = @At("RETURN"), cancellable = true)
    private void customMaxInstances(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(
                (int) (cir.getReturnValue() * Config.MOB_COUNT_MULTIPLIER)
        );
    }
}
