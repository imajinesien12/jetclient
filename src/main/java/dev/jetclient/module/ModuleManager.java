package dev.jetclient.module;

import dev.jetclient.input.InputTracker;
import dev.jetclient.module.impl.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.add(new FpsModule());
        MODULES.add(new CpsModule());
        MODULES.add(new KeystrokesModule());
        MODULES.add(new ArmorModule());
        MODULES.add(new CoordsModule());
        MODULES.add(new PotionModule());
        MODULES.add(new CrystalItemsModule());
    }
    public static List<Module> all() { return MODULES; }

    public static void tick(MinecraftClient mc) {
        if (mc.player == null) return;
        for (Module m : MODULES) if (m.isEnabled()) m.tick(mc);
    }
    public static void renderHud(DrawContext ctx, MinecraftClient mc) {
        InputTracker.poll(mc);
        for (Module m : MODULES) if (m.isEnabled()) m.render(ctx, mc);
    }
}
