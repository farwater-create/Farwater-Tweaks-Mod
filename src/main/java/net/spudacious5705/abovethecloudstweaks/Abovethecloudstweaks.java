package net.spudacious5705.abovethecloudstweaks;


import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.*;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;


@Mod(Abovethecloudstweaks.MODID)
public class Abovethecloudstweaks {

    public static final String MODID = "abovethecloudstweaks";

    public static ResourceLocation id(@NotNull String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }


    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, MODID);

    public static final DeferredHolder<MobEffect, MobEffect> HUNGRY =
            MOB_EFFECTS.register("hungry", HungryEffect::sup);

    public static final DeferredHolder<MobEffect, MobEffect> PRIME =
            MOB_EFFECTS.register("prime", PrimeEffect::sup);

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MODID);

    public static final Supplier<AttachmentType<Boolean>> IS_TAME = ATTACHMENT_TYPES.register(
            "animal_tame",
            () -> AttachmentType.builder(() -> false)
                    .serialize(Codec.BOOL)
                    .sync(ByteBufCodecs.BOOL)
                    .build()
    );
    public static final Supplier<AttachmentType<Integer>> HUNGER = ATTACHMENT_TYPES.register(
            "animal_hunger",
            () -> AttachmentType.builder(() -> 1)
                    .serialize(Codec.INT)
                    .sync(ByteBufCodecs.INT)
                    .build()
    );
    public static final Supplier<AttachmentType<Integer>> WEIGHT = ATTACHMENT_TYPES.register(
            "animal_weight",
            () -> AttachmentType.builder(() -> 1)
                    .serialize(Codec.INT)
                    .sync(ByteBufCodecs.INT)
                    .build()
    );

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
        DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MODID);

    public static final Supplier<MapCodec<? extends IGlobalLootModifier>> WEIGHT_MULTIPLIER =
        LOOT_MODIFIER_SERIALIZERS.register("weight_multiplier", () -> LivestockLootModifier.CODEC);

    public Abovethecloudstweaks(IEventBus modEventBus, ModContainer modContainer) {

        MOB_EFFECTS.register(modEventBus);

        ATTACHMENT_TYPES.register(modEventBus);

        LOOT_MODIFIER_SERIALIZERS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

}
