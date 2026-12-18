package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Tepi layar berkedip merah saat HP 3 hati atau kurang. */
public class LowHpModule extends Module {
    public LowHpModule() { super("lowhp", "Alert HP Rendah", "Layar berkedip merah saat HP kritis", "Crystal", true); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        if (mc.player.getHealth() > 6f) return;
        int w = ctx.getScaledWindowWidth(), h = ctx.getScaledWindowHeight(), t = 36;
        int a = 0x40 + (int) (0x40 * (0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 180.0)));
        int c = (a << 24) | 0xDC2626, z = 0x00DC2626;
        ctx.fillGradient(0, 0, w, t, c, z);
        ctx.fillGradient(0, h - t, w, h, z, c);
    }
}
