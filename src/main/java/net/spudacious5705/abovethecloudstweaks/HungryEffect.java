package net.spudacious5705.abovethecloudstweaks;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.*;


public class HungryEffect extends MobEffect {

    public HungryEffect() {
        super(MobEffectCategory.NEUTRAL, 0x686668);
    }

    public static MobEffect sup(ResourceLocation resourceLocation) {
        return new HungryEffect()
                .withSoundOnAdded(SoundEvents.HORSE_EAT);
    }
}