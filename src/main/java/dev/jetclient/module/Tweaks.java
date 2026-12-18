package dev.jetclient.module;

import dev.jetclient.JetClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

/** Aksi untuk FuncModule. Semuanya memakai opsi bawaan game (tanpa render kustom). */
@SuppressWarnings({"unchecked", "rawtypes"})
public final class Tweaks {
    private static Object pm; private static boolean saved, sh; private static int bb; private static CloudRenderMode cm;
    private static int fps = -1, fov, nvTick; private static boolean zooming, chunkOn;

    public static void liteOn(MinecraftClient mc) {
        if (saved) return;
        saved = true;
        var o = mc.options;
        SimpleOption particles = o.getParticles();
        pm = particles.getValue(); sh = o.getEntityShadows().getValue(); bb = o.getBiomeBlendRadius().getValue(); cm = o.getCloudRenderMode().getValue();
        // Tanpa menyebut nama class enum partikel (namanya berbeda antar versi mapping): pilih konstanta MINIMAL, atau yang terakhir.
        Object[] all = ((Enum) pm).getDeclaringClass().getEnumConstants();
        Object min = all[all.length - 1];
        for (Object x : all) if (((Enum) x).name().equals("MINIMAL")) min = x;
        particles.setValue(min);
        o.getEntityShadows().setValue(false);
        o.getBiomeBlendRadius().setValue(0);
        o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
    }
    public static void liteOff(MinecraftClient mc) {
        if (!saved) return;
        var o = mc.options;
        SimpleOption particles = o.getParticles();
        particles.setValue(pm);
        o.getEntityShadows().setValue(sh); o.getBiomeBlendRadius().setValue(bb); o.getCloudRenderMode().setValue(cm);
        saved = false;
    }
    public static void fpsOn(MinecraftClient mc) { if (fps >= 0) return; fps = mc.options.getMaxFps().getValue(); mc.options.getMaxFps().setValue(60); }
    public static void fpsOff(MinecraftClient mc) { if (fps < 0) return; mc.options.getMaxFps().setValue(fps); fps = -1; }

    public static void hitboxes(MinecraftClient mc, boolean on) { mc.getEntityRenderDispatcher().setRenderHitboxes(on); }
    public static void chunk(MinecraftClient mc, boolean on) { if (on != chunkOn) { mc.debugRenderer.toggleShowChunkBorder(); chunkOn = on; } }

    public static void fullbright(MinecraftClient mc) {
        if (++nvTick % 100 != 1) return;
        mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
    }
    public static void fullbrightOff(MinecraftClient mc) { if (mc.player != null) mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION); }

    public static void sprint(MinecraftClient mc) {
        if (mc.options.forwardKey.isPressed() && !mc.player.isSneaking() && !mc.player.isUsingItem()) mc.options.sprintKey.setPressed(true);
    }
    public static void sprintOff(MinecraftClient mc) { mc.options.sprintKey.setPressed(false); }

    public static void zoom(MinecraftClient mc) {
        boolean down = JetClient.zoomKey.isPressed() && mc.currentScreen == null;
        if (down && !zooming) { zooming = true; fov = mc.options.getFov().getValue(); mc.options.getFov().setValue(30); mc.options.smoothCameraEnabled = true; }
        else if (!down && zooming) zoomOff(mc);
    }
    public static void zoomOff(MinecraftClient mc) {
        if (!zooming) return;
        zooming = false; mc.options.getFov().setValue(fov); mc.options.smoothCameraEnabled = false;
    }
}
