package net.spudacious5705.abovethecloudstweaks.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelPlot.class)
public class Sable_DimThread_LoadPatch {

    @Definition(id = "getLevel", method = "Ldev/ryanhcode/sable/sublevel/SubLevel;getLevel()Lnet/minecraft/world/level/Level;")
    @Expression("? = ?.getLevel()")
    @Inject(
            method = "onBlockChange",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER),
            cancellable = true
    )
    private static void onBlockChange(BlockPos pos, BlockState state, CallbackInfo ci, @Local(name = "level") Level level) {
        if(level == null) ci.cancel();
    }

}
