package net.spudacious5705.abovethecloudstweaks.mixin;


import com.llamalad7.mixinextras.sugar.Local;
import com.p1nero.cataclysm_dimension.CataclysmDimensionMod;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.spudacious5705.abovethecloudstweaks.Abovethecloudstweaks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(CataclysmDimensionMod.class)
public class CataclysmEyeUse {


    @Inject(
            method = "onItemUse",
            at = @At("HEAD"),
            cancellable = true
    )
    private void removeOnItemUse(LivingEntityUseItemEvent event, CallbackInfo ci) {

    }
    @Inject(
        method = "onItemUse",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemCooldowns;isOnCooldown(Lnet/minecraft/world/item/Item;)Z"
        )
    )
    private void injectCustomFunction(LivingEntityUseItemEvent event, CallbackInfo ci, @Local(name = "player") Player player) {
        if(player instanceof ServerPlayer sp) Abovethecloudstweaks.setReturnPoint(sp);
    }
}