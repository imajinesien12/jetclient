package dev.jetclient.module;

import dev.jetclient.config.JetConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public abstract class Module {
    public final String id, name, desc, category;
    private final boolean defaultOn;

    protected Module(String id, String name, String desc, String category, boolean defaultOn) {
        this.id = id; this.name = name; this.desc = desc; this.category = category; this.defaultOn = defaultOn;
    }
    public boolean isEnabled() { return JetConfig.enabled.getOrDefault(id, defaultOn); }
    public void toggle() { JetConfig.enabled.put(id, !isEnabled()); JetConfig.save(); }
    public void tick(MinecraftClient mc) {}
    public abstract void render(DrawContext ctx, MinecraftClient mc);
}
