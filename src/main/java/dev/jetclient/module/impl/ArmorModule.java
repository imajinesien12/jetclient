package dev.jetclient.module.impl;

import dev.jetclient.module.*;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

/** Ikon armor asli dari game + angka durability (hijau/kuning/merah). */
public class ArmorModule extends Module {
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    public ArmorModule() { super("armor", "Armor Status", "Ikon + durability armor", "PvP", true); }

    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        int x = ctx.getScaledWindowWidth() - 60, y = ctx.getScaledWindowHeight() - 6 - 4 * 18;
        for (EquipmentSlot slot : SLOTS) {
            ItemStack s = mc.player.getEquippedStack(slot);
            if (!s.isEmpty()) {
                ctx.drawItem(s, x, y);
                if (s.isDamageable()) {
                    int left = s.getMaxDamage() - s.getDamage();
                    float pct = (float) left / s.getMaxDamage();
                    int col = pct > 0.5f ? 0xFF5EEAD4 : pct > 0.25f ? 0xFFFBBF24 : 0xFFF87171;
                    ctx.drawText(mc.textRenderer, String.valueOf(left), x + 20, y + 4, col, true);
                }
            }
            y += 18;
        }
    }
}
