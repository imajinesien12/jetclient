package dev.jetclient.mixin;

import dev.jetclient.module.Stats;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Menghitung totem pop (status 35). Hanya membaca paket, tidak menyentuh rendering. */
@Mixin(ClientPlayNetworkHandler.class)
public class PopMixin {
    @Inject(method = "onEntityStatus", at = @At("HEAD"))
    private void jet$pop(EntityStatusS2CPacket packet, CallbackInfo ci) {
        if (packet.getStatus() != 35) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null) return;
        Entity e = packet.getEntity(mc.world);
        if (e == null) return;
        if (e == mc.player) Stats.myPops++; else Stats.theirPops++;
    }
}
