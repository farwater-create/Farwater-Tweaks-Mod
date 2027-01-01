package net.spudacious5705.abovethecloudstweaks;


import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class LivestockLootModifier extends LootModifier {
    public static final MapCodec<LivestockLootModifier> CODEC = RecordCodecBuilder.mapCodec(inst ->
            codecStart(inst).apply(inst, LivestockLootModifier::new)
    );

    public LivestockLootModifier(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        if (entity == null) {
            return generatedLoot;
        }

        int weight = entity.getData(Abovethecloudstweaks.WEIGHT) -1;
        if (weight <= 0) {
            return generatedLoot;
        }

        RandomSource random = context.getRandom();

        switch (entity) {
            case Cow cow -> {
                Item beefItem = entity.isOnFire() ? Items.COOKED_BEEF : Items.BEEF;
                int extraBeef = random.nextIntBetweenInclusive(weight, weight * 3);
                generatedLoot.add(new ItemStack(beefItem, extraBeef));

                int extraLeather = random.nextIntBetweenInclusive(1, weight * 2);
                generatedLoot.add(new ItemStack(Items.LEATHER, extraLeather));
                return generatedLoot;
            }
            case Sheep sheep -> {
                Item item = entity.isOnFire() ? Items.COOKED_MUTTON : Items.MUTTON;

                generatedLoot.add(new ItemStack(item, random.nextIntBetweenInclusive(weight, weight * 2)));
                return generatedLoot;
            }
            case Pig pig -> {
                Item item = entity.isOnFire() ? Items.COOKED_PORKCHOP : Items.PORKCHOP;

                generatedLoot.add(new ItemStack(item, random.nextIntBetweenInclusive(weight, weight * 3)));
                return generatedLoot;
            }
            default -> {
            }
        }

        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
