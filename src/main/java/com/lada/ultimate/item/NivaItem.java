package com.lada.ultimate.item;

import com.lada.ultimate.registry.ModEntities;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;

public class NivaItem extends Item {
    public NivaItem(Properties properties) { super(properties); }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;
        Vec3 place = Vec3.atBottomCenterOf(context.getClickedPos().relative(context.getClickedFace()));
        Entity vehicle = ModEntities.NIVA.get().create(level);
        if (vehicle == null) return InteractionResult.FAIL;
        vehicle.moveTo(place.x, place.y, place.z, context.getRotation(), 0);
        if (!level.noCollision(vehicle)) return InteractionResult.FAIL;
        level.addFreshEntity(vehicle);
        if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) context.getItemInHand().shrink(1);
        return InteractionResult.CONSUME;
    }
}
