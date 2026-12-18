package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;

/** Angka damage yang naik dan memudar di dekat crosshair saat HP target turun. */
public class DamageModule extends Module {
    private int id = -1; private float hp; private long at; private String text = "";
    public DamageModule() { super("dmg", "Damage Indicator", "Angka damage melayang", "Crystal", true); }

    @Override public void tick(MinecraftClient mc) {
        if (mc.targetedEntity instanceof LivingEntity le) {
            if (le.getId() == id && le.getHealth() < hp - 0.01f) { text = String.format("-%.1f", hp - le.getHealth()); at = System.currentTimeMillis(); }
            id = le.getId(); hp = le.getHealth();
        }
    }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        long el = System.currentTimeMillis() - at;
        if (el > 900) return;
        int alpha = (int) (255 * (1 - el / 900f));
        if (alpha < 8) return;
        int x = ctx.getScaledWindowWidth() / 2 + 8, y = ctx.getScaledWindowHeight() / 2 - 14 - (int) (el / 40);
        ctx.drawText(mc.textRenderer, text, x, y, (alpha << 24) | 0xFCA5A5, true);
    }
}
