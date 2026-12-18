package dev.jetclient.module;

import net.minecraft.client.MinecraftClient;
import java.util.function.Consumer;

/** Modul tanpa tampilan: menjalankan aksi saat dinyalakan/dimatikan dan/atau tiap tick. */
public class FuncModule extends Module {
    private final Consumer<MinecraftClient> on, off, tick;
    public FuncModule(String id, String name, String desc, String cat, boolean def,
                      Consumer<MinecraftClient> on, Consumer<MinecraftClient> off, Consumer<MinecraftClient> tick) {
        super(id, name, desc, cat, def);
        this.on = on; this.off = off; this.tick = tick;
    }
    @Override public void tick(MinecraftClient mc) { if (tick != null) tick.accept(mc); }
    @Override protected void onChanged(MinecraftClient mc, boolean e) {
        if (e) { if (on != null) on.accept(mc); } else if (off != null) off.accept(mc);
    }
    @Override public void applyOnStart(MinecraftClient mc) { if (isEnabled() && on != null) on.accept(mc); }
}
