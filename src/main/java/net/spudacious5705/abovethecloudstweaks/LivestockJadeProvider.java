package net.spudacious5705.abovethecloudstweaks;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Animal;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum LivestockJadeProvider implements IEntityComponentProvider, IServerDataProvider<EntityAccessor> {
    INSTANCE;

    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(Abovethecloudstweaks.MODID, "livestock_status");

    @Override
    public ResourceLocation getUid() {
        return UID;
    }

    // Runs on the SERVER: reads your DataAttachment and sends it to the client looking at the mob
    @Override
    public void appendServerData(CompoundTag data, EntityAccessor accessor) {
        if (accessor.getEntity() instanceof Animal animal) {// check for cow/pig/sheep already done

            if(animal.getData(Abovethecloudstweaks.IS_TAME)){
                data.putInt("hunger", animal.getData(Abovethecloudstweaks.HUNGER));
                data.putInt("weight", animal.getData(Abovethecloudstweaks.WEIGHT));
                data.putInt("maxweight", Config.LIVESTOCK_MAX_WEIGHT);
            }

        }
    }

    // Runs on the CLIENT: renders the line in Jade's tooltip

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
         CompoundTag serverData = entityAccessor.getServerData();
        if (serverData.contains("hunger")) {
            int hunger = serverData.getInt("hunger");
            iTooltip.add(Component.literal("Hunger: " + hunger +"/8"));
        }
        if (serverData.contains("weight") && serverData.contains("maxweight") ) {
            int weight = serverData.getInt("weight");
            int max = serverData.getInt("maxweight");

            iTooltip.add(Component.literal("Weight: " + weight +"/"+ max));
        }
    }
}