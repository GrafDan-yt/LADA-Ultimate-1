package com.lada.ultimate.registry;

import com.lada.ultimate.LadaUltimate;
import com.lada.ultimate.item.NivaItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, LadaUltimate.MOD_ID);
    public static final RegistryObject<Item> NIVA_ITEM = ITEMS.register("niva", () -> new NivaItem(new Item.Properties().stacksTo(1)));
    private ModItems() {}
}
