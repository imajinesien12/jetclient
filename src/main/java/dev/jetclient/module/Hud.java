package dev.jetclient.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class Hud {
    public static final int BG = 0x80000000, ON = 0xB04FC3F7, WHITE = 0xFFFFFFFF;
    public static boolean lite; // Mode Hemat: tanpa kotak latar (lebih sedikit draw call)
    public static void label(DrawContext c, MinecraftClient mc, String s, int x, int y) {
        if (!lite) c.fill(x - 3, y - 2, x + mc.textRenderer.getWidth(s) + 3, y + 10, BG);
        c.drawText(mc.textRenderer, s, x, y, WHITE, true);
    }
}
