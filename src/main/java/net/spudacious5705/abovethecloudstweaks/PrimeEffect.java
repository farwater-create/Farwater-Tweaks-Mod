package net.spudacious5705.abovethecloudstweaks;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;


public class PrimeEffect extends MobEffect {

    public PrimeEffect() {
        super(MobEffectCategory.NEUTRAL, 0xffe32b);
    }

    public static MobEffect sup(ResourceLocation resourceLocation) {
        return new PrimeEffect()
                .withSoundOnAdded(SoundEvents.PLAYER_LEVELUP);
    }
}