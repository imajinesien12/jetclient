package dev.jetclient.module.impl;

import dev.jetclient.input.InputTracker;
import dev.jetclient.module.*;
import dev.jetclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

/** Keyboard lengkap + gambar mouse di kiri bawah. Ubah ROWS untuk menambah/mengurangi tombol. */
public class KeystrokesModule extends Module {
    private record K(String label, int code, int w) {}
    private static K k(String l, int c, int w) { return new K(l, c, w); }
    private static final int[] OFFSET = {0, 8, 12, 0, 0};
    private static final K[][] ROWS = {
        {k("Esc", GLFW.GLFW_KEY_ESCAPE, 18), k("1", GLFW.GLFW_KEY_1, 14), k("2", GLFW.GLFW_KEY_2, 14), k("3", GLFW.GLFW_KEY_3, 14), k("4", GLFW.GLFW_KEY_4, 14), k("5", GLFW.GLFW_KEY_5, 14)},
        {k("Q", GLFW.GLFW_KEY_Q, 14), k("W", GLFW.GLFW_KEY_W, 14), k("E", GLFW.GLFW_KEY_E, 14), k("R", GLFW.GLFW_KEY_R, 14), k("T", GLFW.GLFW_KEY_T, 14)},
        {k("A", GLFW.GLFW_KEY_A, 14), k("S", GLFW.GLFW_KEY_S, 14), k("D", GLFW.GLFW_KEY_D, 14), k("F", GLFW.GLFW_KEY_F, 14), k("G", GLFW.GLFW_KEY_G, 14)},
        {k("Sh", GLFW.GLFW_KEY_LEFT_SHIFT, 22), k("Z", GLFW.GLFW_KEY_Z, 14), k("X", GLFW.GLFW_KEY_X, 14), k("C", GLFW.GLFW_KEY_C, 14), k("V", GLFW.GLFW_KEY_V, 14), k("B", GLFW.GLFW_KEY_B, 14)},
        {k("Ctl", GLFW.GLFW_KEY_LEFT_CONTROL, 20), k("Alt", GLFW.GLFW_KEY_LEFT_ALT, 18), k("Space", GLFW.GLFW_KEY_SPACE, 58)}
    };

    public KeystrokesModule() { super("keys", "Keystrokes", "Keyboard + mouse", "PvP", true); }

    @Override public void render(DrawContext ctx, MinecraftClient mc) {
        long h = mc.getWindow().getHandle();
        int top = ctx.getScaledWindowHeight() - 6 - ROWS.length * 16;
        int maxX = 0;
        for (int r = 0; r < ROWS.length; r++) {
            int x = 6 + OFFSET[r], y = top + r * 16;
            for (K key : ROWS[r]) {
                boolean on = InputUtil.isKeyPressed(h, key.code());
                ctx.fill(x, y, x + key.w(), y + 14, on ? Hud.ON : Hud.BG);
                ctx.drawText(mc.textRenderer, key.label(), x + (key.w() - mc.textRenderer.getWidth(key.label())) / 2, y + 3, on ? 0xFF04243F : Hud.WHITE, false);
                x += key.w() + 2;
            }
            maxX = Math.max(maxX, x);
        }
        int mx = maxX + 6, my = top + 8; // mouse: dua tombol di atas badan
        ctx.fill(mx, my, mx + 16, my + 26, Hud.BG);
        ctx.fill(mx, my, mx + 8, my + 14, InputTracker.leftDown ? Hud.ON : 0x40FFFFFF);
        ctx.fill(mx + 8, my, mx + 16, my + 14, InputTracker.rightDown ? Hud.ON : 0x40FFFFFF);
        ctx.fill(mx + 7, my + 2, mx + 9, my + 8, 0xA0FFFFFF); // scroll wheel
    }
}
