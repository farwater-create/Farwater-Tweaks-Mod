package net.spudacious5705.abovethecloudstweaks.mixin;


import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.spudacious5705.abovethecloudstweaks.Abovethecloudstweaks;
import net.spudacious5705.abovethecloudstweaks.LivestockHungerGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.minecraft.world.entity.AgeableMob.getSpeedUpSecondsWhenFeeding;

@Mixin(Sheep.class)
public abstract class SheepMixin {

    @Inject(
    method = "mobInteract",
    at = @At("HEAD"),
    cancellable = true
    )
    public void mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        Sheep pig = (Sheep) (Object) this;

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
        Sheep sheep = (Sheep) (Object) this;
        sheep.goalSelector.addGoal(8, new LivestockHungerGoal(sheep));
    }

}
