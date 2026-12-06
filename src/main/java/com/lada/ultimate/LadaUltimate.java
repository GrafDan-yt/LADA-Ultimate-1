package com.lada.ultimate;

import com.lada.ultimate.registry.ModEntities;
import com.lada.ultimate.registry.ModItems;
import com.lada.ultimate.network.ModNetwork;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(LadaUltimate.MOD_ID)
public class LadaUltimate {
    public static final String MOD_ID = "lada";

    public LadaUltimate() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITY_TYPES.register(bus);
        ModItems.ITEMS.register(bus);
        ModNetwork.register();
    }
}
