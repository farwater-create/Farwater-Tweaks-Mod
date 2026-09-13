package net.spudacious5705.abovethecloudstweaks.mixin;

import com.mojang.logging.LogUtils;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelReactionWheel;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(LevelPlot.class)
public class Sable_DimThread_LoadPatch {

    @Final
    @Shadow
    @NotNull
    private SubLevel subLevel;

    @Final
    @Shadow
    protected Object2ObjectOpenHashMap<BlockPos, BlockEntitySubLevelActor> blockEntityActors;

    @Final
    @Shadow
    private Object2ObjectOpenHashMap<BlockPos, BlockEntitySubLevelReactionWheel> blockEntityReactionWheels;


    /**
     * @author Spudacious
     * @reason Null check for level to prevent crash with dimthreads
     */
    @Overwrite
    public void onBlockChange(BlockPos pos, BlockState state) {
        try {
            Level level = this.subLevel.getLevel();
            BlockEntity blockEntity = level.getBlockEntity(pos);
            BlockEntitySubLevelActor actor = blockEntity instanceof BlockEntitySubLevelActor ? (BlockEntitySubLevelActor) blockEntity : null;
            if (actor != null) {
                this.blockEntityActors.put(pos, actor);
            } else {
                this.blockEntityActors.remove(pos);
            }

            if (blockEntity instanceof BlockEntitySubLevelReactionWheel reactionWheel) {
                this.blockEntityReactionWheels.put(pos, reactionWheel);
                SubLevel var8 = this.subLevel;
                if (var8 instanceof ServerSubLevel serverSubLevel) {
                    serverSubLevel.getReactionWheelManager().wheelChanged(pos, reactionWheel, true);
                }
            } else {
                BlockEntitySubLevelReactionWheel reactionWheel = this.blockEntityReactionWheels.remove(pos);
                if (reactionWheel != null) {
                    SubLevel var9 = this.subLevel;
                    if (var9 instanceof ServerSubLevel) {
                        ServerSubLevel serverSubLevel = (ServerSubLevel) var9;
                        serverSubLevel.getReactionWheelManager().wheelChanged(pos, reactionWheel, false);
                    }
                }
            }
        } catch (Exception e) {
            LogUtils.getLogger().error("Caught exception. Ask Spud: \n", e);
        }

    }

}
