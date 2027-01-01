package net.spudacious5705.abovethecloudstweaks;

import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Sheep;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerEntityDataProvider(LivestockJadeProvider.INSTANCE, Cow.class);
        registration.registerEntityDataProvider(LivestockJadeProvider.INSTANCE, Sheep.class);
        registration.registerEntityDataProvider(LivestockJadeProvider.INSTANCE, Pig.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(LivestockJadeProvider.INSTANCE, Cow.class);
        registration.registerEntityComponent(LivestockJadeProvider.INSTANCE, Sheep.class);
        registration.registerEntityComponent(LivestockJadeProvider.INSTANCE, Pig.class);
    }
}