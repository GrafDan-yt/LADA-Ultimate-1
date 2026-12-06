package com.lada.ultimate.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import net.minecraft.network.protocol.Packet;

public class NivaEntity extends Entity {
    private static final double MAX_SPEED = 0.32D; // initial tuning; refine with in-game testing
    private float steering;
    private float throttle;
    private boolean braking;

    public NivaEntity(EntityType<? extends NivaEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public Packet<?> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) {
        steering = tag.getFloat("Steering");
    }

    @Override
    protected void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) {
        tag.putFloat("Steering", steering);
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 motion = getDeltaMovement();
        if (isVehicle() && !level().isClientSide) {
            float yaw = getYRot();
            if (Math.abs(throttle) > 0.001F) {
                yaw += steering * (float) (Math.abs(motion.horizontalDistance()) * 8.0D) * (throttle < 0 ? -1.0F : 1.0F);
                setYRot(yaw);
                setYBodyRot(yaw);
                double radians = Math.toRadians(yaw);
                double acceleration = throttle * 0.025D;
                motion = motion.add(-Math.sin(radians) * acceleration, 0, Math.cos(radians) * acceleration);
                double horizontal = motion.horizontalDistance();
                if (horizontal > MAX_SPEED) motion = new Vec3(motion.x * MAX_SPEED / horizontal, motion.y, motion.z * MAX_SPEED / horizontal);
            }
            if (braking) motion = new Vec3(motion.x * 0.65D, motion.y, motion.z * 0.65D);
        }
        if (onGround()) motion = new Vec3(motion.x * 0.96D, 0, motion.z * 0.96D);
        else motion = motion.add(0, -0.04D, 0);
        setDeltaMovement(motion);
        move(MoverType.SELF, motion);
        if (horizontalCollision) setDeltaMovement(getDeltaMovement().multiply(0.45D, 1.0D, 0.45D));
    }

    public void applyControls(float throttle, float steering, boolean braking) {
        this.throttle = Math.max(-1.0F, Math.min(1.0F, throttle));
        this.steering = Math.max(-1.0F, Math.min(1.0F, steering));
        this.braking = braking;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!level().isClientSide && !player.isShiftKeyDown() && getPassengers().isEmpty()) {
            player.startRiding(this);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public boolean canAddPassenger(Entity passenger) {
        return getPassengers().size() < 2;
    }

    @Override
    protected boolean canRide(Entity vehicle) {
        return true;
    }

    @Override
    public void positionRider(Entity passenger, MoveFunction callback) {
        if (!hasPassenger(passenger)) return;
        double sideOffset = passenger == getPassengers().get(0) ? 0.0D : 0.45D;
        callback.accept(passenger, getX() + sideOffset, getY() + 0.75D, getZ());
    }

    @Override
    public boolean isPickable() {
        return true;
    }
}
