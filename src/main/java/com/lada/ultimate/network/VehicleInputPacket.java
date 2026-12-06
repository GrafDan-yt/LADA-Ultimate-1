package com.lada.ultimate.network;

import com.lada.ultimate.entity.NivaEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class VehicleInputPacket {
    private final float throttle;
    private final float steering;
    private final boolean braking;

    public VehicleInputPacket(float throttle, float steering, boolean braking) {
        this.throttle = throttle;
        this.steering = steering;
        this.braking = braking;
    }

    public static void encode(VehicleInputPacket packet, FriendlyByteBuf buffer) {
        buffer.writeFloat(packet.throttle);
        buffer.writeFloat(packet.steering);
        buffer.writeBoolean(packet.braking);
    }

    public static VehicleInputPacket decode(FriendlyByteBuf buffer) {
        return new VehicleInputPacket(buffer.readFloat(), buffer.readFloat(), buffer.readBoolean());
    }

    public static void handle(VehicleInputPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null && player.getVehicle() instanceof NivaEntity niva
                    && !niva.getPassengers().isEmpty() && niva.getPassengers().get(0) == player) {
                niva.applyControls(packet.throttle, packet.steering, packet.braking);
            }
        });
        context.setPacketHandled(true);
    }
}
