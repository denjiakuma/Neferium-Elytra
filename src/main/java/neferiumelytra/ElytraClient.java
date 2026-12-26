package neferiumelytra;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.Vec3;

public class ElytraClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            var player = client.player;
            if (player == null || client.isPaused() || !player.isFallFlying() || !client.options.keyJump.isDown()) return;
            CustomData data = player.getItemBySlot(EquipmentSlot.CHEST).get(DataComponents.CUSTOM_DATA);
            if (data == null || !data.copyTag().contains("neferium_elytra")) return;

            // A gentler version of a firework boost, toward where you look.
            Vec3 look = player.getLookAngle();
            Vec3 speed = player.getDeltaMovement();
            player.setDeltaMovement(speed.add(look.scale(0.08)).add(look.scale(1.5).subtract(speed).scale(0.15)));
        });
    }
}
