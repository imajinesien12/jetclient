package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class CoordsModule extends Module {
    public CoordsModule() { super("coords", "Koordinat", "XYZ + arah", "Survival", true); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        var p = mc.player;
        String dir = p.getHorizontalFacing().asString();
        Hud.label(ctx, mc, String.format("XYZ: %.1f / %.1f / %.1f  [%s]", p.getX(), p.getY(), p.getZ(), dir), 6, 24);
    }
}
