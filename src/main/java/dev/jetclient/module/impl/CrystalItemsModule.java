package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/** Hitung item PvP di inventory (crystal, obsidian, totem, pearl, gapple). Dihitung tiap 10 tick agar ringan. */
public class CrystalItemsModule extends Module {
    private int crystal, obsidian, totem, pearl, gapple, t;
    public CrystalItemsModule() { super("cryitems", "Crystal Items", "Crystal, obsidian, totem, pearl, gapple", "Crystal", true); }

    @Override public void tick(MinecraftClient mc) {
        if (++t % 10 != 0) return;
        crystal = obsidian = totem = pearl = gapple = 0;
        var inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            ItemStack s = inv.getStack(i);
            if (s.isEmpty()) continue;
            if (s.isOf(Items.END_CRYSTAL)) crystal += s.getCount();
            else if (s.isOf(Items.OBSIDIAN)) obsidian += s.getCount();
            else if (s.isOf(Items.TOTEM_OF_UNDYING)) totem += s.getCount();
            else if (s.isOf(Items.ENDER_PEARL)) pearl += s.getCount();
            else if (s.isOf(Items.GOLDEN_APPLE)) gapple += s.getCount();
        }
    }
    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        String[] lines = {"Crystal " + crystal, "Obsidian " + obsidian, "Totem " + totem, "Pearl " + pearl, "Gapple " + gapple};
        int y = ctx.getScaledWindowHeight() / 2 - 30, w = ctx.getScaledWindowWidth();
        for (String s : lines) { Hud.label(ctx, mc, s, w - 9 - mc.textRenderer.getWidth(s), y); y += 14; }
    }
}
