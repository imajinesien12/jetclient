package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.effect.StatusEffectInstance;

public class PotionModule extends Module {
    public PotionModule() { super("potions", "Potion Effects", "Efek aktif + timer", "PvP", true); }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        int y = 6, w = ctx.getScaledWindowWidth();
        for (StatusEffectInstance e : mc.player.getStatusEffects()) {
            if (!e.shouldShowIcon()) continue;
            int sec = e.getDuration() / 20;
            String time = e.isInfinite() ? "inf" : (sec / 60) + ":" + String.format("%02d", sec % 60);
            String s = e.getEffectType().value().getName().getString() + " " + (e.getAmplifier() + 1) + " " + time;
            Hud.label(ctx, mc, s, w - 9 - mc.textRenderer.getWidth(s), y);
            y += 14;
        }
    }
}
