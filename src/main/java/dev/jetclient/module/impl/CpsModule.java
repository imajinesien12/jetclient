package dev.jetclient.module.impl;

import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Tidak dipakai lagi (diganti LabelModule). */
public class CpsModule extends Module {
    public CpsModule() { super("cps_old", "CPS (lama)", "tidak dipakai", "PvP", false); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) { }
}
