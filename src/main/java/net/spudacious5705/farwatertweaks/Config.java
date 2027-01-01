package net.spudacious5705.farwatertweaks;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;


@EventBusSubscriber(modid = FarwaterTweaks.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.DoubleValue DESPAWN_DIST_CFG = BUILDER.comment("Multiplier of the despawn range of mobs")
            .defineInRange("despawn_dist_mul", 0.5, 0, 8);

    private static final ModConfigSpec.DoubleValue MOBCOUNT_MUL_CFG = BUILDER.comment("Multiplier of the mobcap")
            .defineInRange("mobcap_mul", 0.2, 0, 8);

    private static final ModConfigSpec.IntValue LIVESTOCK_MAX_WEIGHT_CFG = BUILDER.comment("Maximum weight (drop multiplier) of livestock")
            .defineInRange("animal_max_weight", 12, 1, 512);

    static final ModConfigSpec SPEC = BUILDER.build();


    public static int LIVESTOCK_MAX_WEIGHT;

    public static double DESPAWN_DIST_MODIFIER;

    public static double MOB_COUNT_MULTIPLIER;


    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        DESPAWN_DIST_MODIFIER = DESPAWN_DIST_CFG.get();
        MOB_COUNT_MULTIPLIER = MOBCOUNT_MUL_CFG.get();

        LIVESTOCK_MAX_WEIGHT = LIVESTOCK_MAX_WEIGHT_CFG.get();
    }
}
