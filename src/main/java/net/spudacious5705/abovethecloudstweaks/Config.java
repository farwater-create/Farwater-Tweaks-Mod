package net.spudacious5705.abovethecloudstweaks;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;


@EventBusSubscriber(modid = Abovethecloudstweaks.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.ConfigValue<String> GIT_LINK_CFG = BUILDER.comment("Link to the kubejs REPO")
            .define("github_link", "https://github.com/farwater-create/s11-kubejs");

    private static final ModConfigSpec.IntValue LIVESTOCK_MAX_WEIGHT_CFG = BUILDER.comment("Maximum weight (drop multiplier) of livestock")
            .defineInRange("animal_max_weight", 12, 1, 512);

    static final ModConfigSpec SPEC = BUILDER.build();


    public static String GITHUB_LINK;
    public static int LIVESTOCK_MAX_WEIGHT;


    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        GITHUB_LINK = GIT_LINK_CFG.get();

        LIVESTOCK_MAX_WEIGHT = LIVESTOCK_MAX_WEIGHT_CFG.get();
    }
}
