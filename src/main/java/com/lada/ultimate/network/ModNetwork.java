package com.lada.ultimate.network;

import com.lada.ultimate.LadaUltimate;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.SimpleChannel;

public final class ModNetwork {
    private static final String VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(LadaUltimate.MOD_ID, "main"),
            () -> VERSION, VERSION::equals, VERSION::equals);

    private ModNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(VehicleInputPacket.class, 0)
                .encoder(VehicleInputPacket::encode)
                .decoder(VehicleInputPacket::decode)
                .consumerMainThread(VehicleInputPacket::handle)
                .add();
    }
}
