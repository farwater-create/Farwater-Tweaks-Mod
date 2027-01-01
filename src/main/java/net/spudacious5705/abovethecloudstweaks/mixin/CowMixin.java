package net.spudacious5705.abovethecloudstweaks.mixin;


import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.spudacious5705.abovethecloudstweaks.Abovethecloudstweaks;
import net.spudacious5705.abovethecloudstweaks.LivestockHungerGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.minecraft.world.entity.AgeableMob.getSpeedUpSecondsWhenFeeding;

@Mixin(Cow.class)
public abstract class CowMixin {



    @Inject(
            method = "mobInteract",
            at = @At("HEAD"),
            cancellable = true
    )
    public void mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        Cow pig = (Cow) (Object) this;

        if(!pig.level().isClientSide() && !pig.isBaby()){

            ItemStack itemstack = player.getItemInHand(hand);
            if (pig.isFood(itemstack)){

                pig.setData(Abovethecloudstweaks.IS_TAME, true);
                int h = pig.getData(Abovethecloudstweaks.HUNGER);
                if(h<8){
                    itemstack.consume(1, player);
                    pig.setData(Abovethecloudstweaks.HUNGER,h+1);
                    pig.removeEffect(Abovethecloudstweaks.HUNGRY);
                    cir.setReturnValue(InteractionResult.sidedSuccess(pig.level().isClientSide));
                    cir.cancel();
                }
            }
        }

    }

    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void addCustomGoals(CallbackInfo ci) {
        Cow cow = (Cow) (Object) this;
        cow.goalSelector.addGoal(8, new LivestockHungerGoal(cow));
    }

}
