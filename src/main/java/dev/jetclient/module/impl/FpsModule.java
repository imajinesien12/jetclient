package dev.jetclient.module.impl;

import dev.jetclient.module.Hud;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Tidak dipakai lagi (diganti LabelModule). Dibiarkan agar upload ulang tidak meninggalkan file lama yang rusak. */
public class FpsModule extends Module {
    public FpsModule() { super("fps_old", "FPS (lama)", "tidak dipakai", "Utility", false); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) { Hud.label(ctx, mc, mc.getCurrentFps() + " FPS", 6, 6); }
}
