package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class FpsModule extends Module {
    private int last = -1; private String text = "";
    public FpsModule() { super("fps", "FPS Counter", "Tampilkan FPS", "Utility", true); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        int fps = mc.getCurrentFps();
        if (fps != last) { last = fps; text = fps + " FPS"; } // string hanya dibuat ulang jika berubah
        Hud.label(ctx, mc, text, 6, 6);
    }
}
