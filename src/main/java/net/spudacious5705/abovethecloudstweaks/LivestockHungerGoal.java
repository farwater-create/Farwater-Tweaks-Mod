package net.spudacious5705.abovethecloudstweaks;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.Animal;

public class LivestockHungerGoal extends Goal {
    private final Animal animal;

    public LivestockHungerGoal(Animal animal) {
        this.animal = animal;
    }

    @Override
    public boolean canUse() {
        return animal.getData(Abovethecloudstweaks.IS_TAME);
    }

    @Override
    public void tick() {
        if (animal.tickCount % 2400 == 0 || animal.tickCount % 2400 == 1 && animal.tickCount > 0) {
            int h = animal.getData(Abovethecloudstweaks.HUNGER);
            int w = animal.getData(Abovethecloudstweaks.WEIGHT);

            if(h > 0){
                h--;
                animal.setData(Abovethecloudstweaks.HUNGER, h);
                if(w<Config.LIVESTOCK_MAX_WEIGHT){
                    w++;
                    animal.setData(Abovethecloudstweaks.WEIGHT, w);
                }

            }
            if(w >= Config.LIVESTOCK_MAX_WEIGHT) {
                animal.addEffect(
                        new MobEffectInstance(
                                Abovethecloudstweaks.PRIME,
                                2400, // Duration (200 ticks = 10 seconds)
                                0,   // Amplifier (0 is level 1, 1 is level 2)
                                false, // Ambient effect
                                true,  // Show particles
                                false   // Show icon
                        ));
                return;
            }
            if(h <= 0){
                animal.addEffect(
                    new MobEffectInstance(
                        Abovethecloudstweaks.HUNGRY,
                        2400, // Duration (200 ticks = 10 seconds)
                        0,   // Amplifier (0 is level 1, 1 is level 2)
                        false, // Ambient effect
                        true,  // Show particles
                        false   // Show icon
                        ));
            }

        }
    }

}
