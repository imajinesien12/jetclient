package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Mode Sinematik: bar film hitam; modul HUD lain disembunyikan oleh ModuleManager. */
public class CineModule extends Module {
    public CineModule() { super("cine", "Mode Sinematik", "Sembunyikan HUD + bar film", "Roleplay", false); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        int w = ctx.getScaledWindowWidth(), h = ctx.getScaledWindowHeight(), b = h * 12 / 100;
        ctx.fill(0, 0, w, b, 0xFF000000);
        ctx.fill(0, h - b, w, h, 0xFF000000);
    }
}
