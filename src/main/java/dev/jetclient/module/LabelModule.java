package dev.jetclient.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import java.util.function.Function;

/** Modul teks sederhana: isi teks dari lambda, posisi dari anchor. Teks null/kosong = tidak digambar. */
public class LabelModule extends Module {
    public enum Anchor { TL, TR, TC, BC }
    private final Anchor a; private final int dx, dy; private final Function<MinecraftClient, String> f;

    public LabelModule(String id, String name, String desc, String cat, boolean def, Anchor a, int dx, int dy, Function<MinecraftClient, String> f) {
        super(id, name, desc, cat, def);
        this.a = a; this.dx = dx; this.dy = dy; this.f = f;
    }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        String s = f.apply(mc);
        if (s == null || s.isEmpty()) return;
        int tw = mc.textRenderer.getWidth(s), w = ctx.getScaledWindowWidth(), h = ctx.getScaledWindowHeight(), x, y;
        switch (a) {
            case TL: x = dx; y = dy; break;
            case TR: x = w - dx - tw; y = dy; break;
            case TC: x = (w - tw) / 2; y = dy; break;
            default: x = w / 2 + dx; y = h - dy;
        }
        Hud.label(ctx, mc, s, x, y);
    }
}
