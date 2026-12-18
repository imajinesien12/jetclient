package dev.jetclient;

import dev.jetclient.config.JetConfig;
import dev.jetclient.gui.JetScreen;
import dev.jetclient.module.ModuleManager;
import dev.jetclient.module.Stats;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;

public class JetClient implements ClientModInitializer {
    public static KeyBinding menuKey, menuKey2, zoomKey, wpKey;
    private static final KeyBinding[] EMOTE_KEYS = new KeyBinding[4];
    private static final int[] EMOTE_CODES = {GLFW.GLFW_KEY_Y, GLFW.GLFW_KEY_U, GLFW.GLFW_KEY_I, GLFW.GLFW_KEY_O};
    private static final String[] EMOTES = {"*melambaikan tangan*", "*menari*", "*tertawa*", "*mengucapkan terima kasih*"};

    private static KeyBinding key(String id, int code) {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(id, InputUtil.Type.KEYSYM, code, "category.jetclient"));
    }

    @Override public void onInitializeClient() {
        JetConfig.load();
        ModuleManager.init();
        menuKey = key("key.jetclient.menu", GLFW.GLFW_KEY_RIGHT_SHIFT);
        menuKey2 = key("key.jetclient.menu2", GLFW.GLFW_KEY_M);
        zoomKey = key("key.jetclient.zoom", GLFW.GLFW_KEY_C);
        wpKey = key("key.jetclient.waypoint", GLFW.GLFW_KEY_P);
        for (int i = 0; i < 4; i++) EMOTE_KEYS[i] = key("key.jetclient.emote" + (i + 1), EMOTE_CODES[i]);

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (world.isClient && entity instanceof LivingEntity) Stats.onAttack(player, entity);
            return ActionResult.PASS;
        });

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            ModuleManager.tick(mc);
            boolean open = false;
            while (menuKey.wasPressed()) open = true;
            while (menuKey2.wasPressed()) open = true;
            if (open && mc.currentScreen == null) mc.setScreen(new JetScreen());
            if (mc.player == null) return;
            while (wpKey.wasPressed()) { Stats.wpSet = true; Stats.wx = mc.player.getX(); Stats.wy = mc.player.getY(); Stats.wz = mc.player.getZ(); }
            for (int i = 0; i < 4; i++)
                while (EMOTE_KEYS[i].wasPressed())
                    if (ModuleManager.isOn("emotes") && mc.getNetworkHandler() != null) mc.player.networkHandler.sendChatMessage(EMOTES[i]);
        });
        // HUD lewat DrawContext + GLFW saja; tanpa panggilan OpenGL langsung (dirancang agar cocok dengan VulkanMod, belum diuji).
        HudRenderCallback.EVENT.register((ctx, tick) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null || mc.options.hudHidden) return;
            ModuleManager.renderHud(ctx, mc);
        });
    }
}
