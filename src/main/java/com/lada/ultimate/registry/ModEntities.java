package com.lada.ultimate.registry;

import com.lada.ultimate.LadaUltimate;
import com.lada.ultimate.entity.NivaEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, LadaUltimate.MOD_ID);

    public static final RegistryObject<EntityType<NivaEntity>> NIVA =
            ENTITY_TYPES.register("niva", () -> EntityType.Builder
                    .of(NivaEntity::new, MobCategory.MISC)
                    .sized(1.8F, 1.65F)
                    .clientTrackingRange(10)
                    .updateInterval(3)
                    .build("niva"));

    private ModEntities() {}
}
