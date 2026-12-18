package dev.jetclient.module.impl;

import dev.jetclient.input.InputTracker;
import dev.jetclient.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class CpsModule extends Module {
    public CpsModule() { super("cps", "CPS Counter", "Klik kiri | kanan per detik", "PvP", true); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        int x = ctx.getScaledWindowWidth() / 2 + 100, y = ctx.getScaledWindowHeight() - 18;
        Hud.label(ctx, mc, InputTracker.leftCps() + " | " + InputTracker.rightCps() + " CPS", x, y);
    }
}
