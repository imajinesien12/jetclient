package dev.jetclient.module.impl;

import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Tidak dipakai lagi (diganti LabelModule). */
public class CoordsModule extends Module {
    public CoordsModule() { super("coords_old", "Koordinat (lama)", "tidak dipakai", "Survival", false); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) { }
}
