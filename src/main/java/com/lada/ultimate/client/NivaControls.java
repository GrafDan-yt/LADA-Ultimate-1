package com.lada.ultimate.client;

import com.lada.ultimate.LadaUltimate;
import com.lada.ultimate.entity.NivaEntity;
import com.lada.ultimate.network.ModNetwork;
import com.lada.ultimate.network.VehicleInputPacket;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = LadaUltimate.MOD_ID, value = Dist.CLIENT)
public final class NivaControls {
    private static final KeyMapping FORWARD = new KeyMapping("key.lada.forward", GLFW.GLFW_KEY_W, "key.categories.lada");
    private static final KeyMapping BACK = new KeyMapping("key.lada.back", GLFW.GLFW_KEY_S, "key.categories.lada");
    private static final KeyMapping LEFT = new KeyMapping("key.lada.left", GLFW.GLFW_KEY_A, "key.categories.lada");
    private static final KeyMapping RIGHT = new KeyMapping("key.lada.right", GLFW.GLFW_KEY_D, "key.categories.lada");
    private static final KeyMapping BRAKE = new KeyMapping("key.lada.brake", GLFW.GLFW_KEY_SPACE, "key.categories.lada");

    private NivaControls() {}

    @Mod.EventBusSubscriber(modid = LadaUltimate.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class Registration {
        @SubscribeEvent
        public static void registerKeys(RegisterKeyMappingsEvent event) {
            event.register(FORWARD);
            event.register(BACK);
            event.register(LEFT);
            event.register(RIGHT);
            event.register(BRAKE);
        }
    }

    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || !(minecraft.player.getVehicle() instanceof NivaEntity)) return;
        float throttle = (FORWARD.isDown() ? 1.0F : 0.0F) - (BACK.isDown() ? 1.0F : 0.0F);
        float steering = (LEFT.isDown() ? 1.0F : 0.0F) - (RIGHT.isDown() ? 1.0F : 0.0F);
        ModNetwork.CHANNEL.sendToServer(new VehicleInputPacket(throttle, steering, BRAKE.isDown()));
    }
}
