package dev.jetclient.module;

import dev.jetclient.input.InputTracker;
import dev.jetclient.module.impl.*;
import dev.jetclient.module.LabelModule.Anchor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();
    private static boolean applied;

    private static String durability(MinecraftClient mc) {
        String[] n = {"Helm", "Dada", "Celana", "Sepatu"};
        EquipmentSlot[] s = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        for (int i = 0; i < 4; i++) {
            ItemStack st = mc.player.getEquippedStack(s[i]);
            if (st.isDamageable() && (st.getMaxDamage() - st.getDamage()) < st.getMaxDamage() * 0.25f) return "! Durability rendah: " + n[i];
        }
        return null;
    }

    public static void init() {
        // PvP
        MODULES.add(new LabelModule("cps", "CPS Counter", "Klik kiri | kanan per detik", "PvP", true, Anchor.BC, 100, 18, mc -> InputTracker.leftCps() + " | " + InputTracker.rightCps() + " CPS"));
        MODULES.add(new KeystrokesModule());
        MODULES.add(new LabelModule("combo", "Combo Counter", "Hit beruntun", "PvP", true, Anchor.TC, 0, 6, mc -> Stats.combo > 0 ? Stats.combo + " Combo" : null));
        MODULES.add(new LabelModule("reach", "Reach Display", "Jarak hit terakhir", "PvP", true, Anchor.TC, 0, 44, mc -> System.currentTimeMillis() - Stats.reachAt < 2000 ? String.format("Reach: %.2f blok", Stats.reach) : null));
        MODULES.add(new FuncModule("hit", "Hitboxes", "Tampilkan kotak hitbox (F3+B)", "PvP", false, mc -> Tweaks.hitboxes(mc, true), mc -> Tweaks.hitboxes(mc, false), null));
        MODULES.add(new ArmorModule());
        MODULES.add(new PotionModule());
        MODULES.add(new LabelModule("target", "Target HUD", "Nama + HP lawan di crosshair", "PvP", true, Anchor.TC, 0, 24,
                mc -> mc.targetedEntity instanceof LivingEntity le ? String.format("%s  %.1f/%.1f HP", le.getName().getString(), le.getHealth(), le.getMaxHealth()) : null));
        // Crystal
        MODULES.add(new CrystalItemsModule());
        MODULES.add(new LabelModule("pops", "Totem Pop Counter", "Pop kamu | lawan", "Crystal", true, Anchor.TL, 6, 78, mc -> "Pop: kamu " + Stats.myPops + " | lawan " + Stats.theirPops));
        MODULES.add(new LabelModule("ccps", "Crystal CPS", "Place | break per detik", "Crystal", true, Anchor.BC, 100, 34, mc -> InputTracker.rightCps() + " place | " + InputTracker.leftCps() + " break"));
        MODULES.add(new DamageModule());
        MODULES.add(new LowHpModule());
        // Survival
        MODULES.add(new LabelModule("coords", "Koordinat", "XYZ + arah", "Survival", true, Anchor.TL, 6, 24,
                mc -> String.format("XYZ: %.1f / %.1f / %.1f  [%s]", mc.player.getX(), mc.player.getY(), mc.player.getZ(), mc.player.getHorizontalFacing().asString())));
        MODULES.add(new LabelModule("clock", "Jam & Hari", "Waktu dalam game", "Survival", true, Anchor.TL, 6, 42, mc -> {
            long t = mc.world.getTimeOfDay(), d = t % 24000;
            return String.format("%02d:%02d  Hari %d", (d / 1000 + 6) % 24, (d % 1000) * 60 / 1000, t / 24000 + 1);
        }));
        MODULES.add(new LabelModule("way", "Waypoint", "Jarak ke titik (tombol P untuk set)", "Survival", true, Anchor.TL, 6, 60,
                mc -> Stats.wpSet ? "Waypoint: " + Math.round(mc.player.getPos().distanceTo(new Vec3d(Stats.wx, Stats.wy, Stats.wz))) + " m" : null));
        MODULES.add(new LabelModule("dura", "Alert Durability", "Peringatan armor hampir rusak", "Survival", true, Anchor.TC, 0, 62, ModuleManager::durability));
        MODULES.add(new FuncModule("chunk", "Batas Chunk", "Garis chunk (F3+G)", "Survival", false, mc -> Tweaks.chunk(mc, true), mc -> Tweaks.chunk(mc, false), null));
        // Roleplay
        MODULES.add(new FuncModule("emotes", "Emote", "Tombol Y/U/I/O kirim aksi RP ke chat", "Roleplay", true, null, null, null));
        MODULES.add(new FuncModule("chat", "Chat RP", "Timestamp di setiap pesan chat", "Roleplay", false, null, null, null));
        MODULES.add(new CineModule());
        // Visual
        MODULES.add(new FuncModule("fb", "Fullbright", "Terang di mana saja (visual saja)", "Visual", false, null, Tweaks::fullbrightOff, Tweaks::fullbright));
        // Performa
        MODULES.add(new FuncModule("lite", "Mode Hemat", "Partikel minimal, tanpa bayangan/awan, HUD tanpa latar", "Performa", false, Tweaks::liteOn, Tweaks::liteOff, null));
        MODULES.add(new FuncModule("fpslimit", "FPS Limit (60)", "Batasi FPS ke 60 agar adem", "Performa", false, Tweaks::fpsOn, Tweaks::fpsOff, null));
        // Utility
        MODULES.add(new LabelModule("fps", "FPS Counter", "Tampilkan FPS", "Utility", true, Anchor.TL, 6, 6, mc -> mc.getCurrentFps() + " FPS"));
        MODULES.add(new LabelModule("ping", "Ping Display", "Latensi server", "Utility", true, Anchor.TL, 62, 6, mc -> {
            if (mc.getNetworkHandler() == null) return null;
            PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            return e == null ? null : e.getLatency() + " ms";
        }));
        MODULES.add(new FuncModule("sprint", "Toggle Sprint", "Sprint otomatis saat maju", "Utility", false, null, Tweaks::sprintOff, Tweaks::sprint));
        MODULES.add(new FuncModule("zoom", "Zoom", "Tahan C", "Utility", true, null, Tweaks::zoomOff, Tweaks::zoom));
    }

    public static List<Module> all() { return MODULES; }
    public static Module get(String id) { for (Module m : MODULES) if (m.id.equals(id)) return m; return null; }
    public static boolean isOn(String id) { Module m = get(id); return m != null && m.isEnabled(); }

    public static void tick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        if (!applied) { applied = true; for (Module m : MODULES) m.applyOnStart(mc); }
        Hud.lite = isOn("lite");
        if (mc.player.hurtTime > 0 || System.currentTimeMillis() - Stats.lastHit > 2000) Stats.combo = 0;
        for (Module m : MODULES) if (m.isEnabled()) m.tick(mc);
    }

    public static void renderHud(DrawContext ctx, MinecraftClient mc) {
        InputTracker.poll(mc);
        if (isOn("cine")) { get("cine").render(ctx, mc); return; }
        for (Module m : MODULES) if (m.isEnabled()) m.render(ctx, mc);
    }
}
