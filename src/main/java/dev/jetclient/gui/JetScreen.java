package dev.jetclient.gui;

import dev.jetclient.module.Module;
import dev.jetclient.module.ModuleManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayList;
import java.util.List;

/** Menu: pencarian, tab kategori, daftar modul dengan scroll (roda mouse). */
public class JetScreen extends Screen {
    private static final String[] CATS = {"Semua", "PvP", "Crystal", "Survival", "Roleplay", "Visual", "Performa", "Utility"};
    private static String cat = "Semua";
    private int scroll = 0, rows = 0;
    private TextFieldWidget search;
    private final List<ButtonWidget> dyn = new ArrayList<>();

    public JetScreen() { super(Text.literal("Jet Client")); }

    @Override protected void init() {
        search = new TextFieldWidget(textRenderer, width / 2 - 160, 10, 320, 18, Text.literal("Cari"));
        search.setPlaceholder(Text.literal("Cari fitur..."));
        search.setChangedListener(s -> { scroll = 0; rebuild(); });
        addDrawableChild(search);
        setInitialFocus(search);
        int bw = 51, x0 = width / 2 - (CATS.length * (bw + 1)) / 2;
        for (int i = 0; i < CATS.length; i++) {
            String c = CATS[i];
            addDrawableChild(ButtonWidget.builder(Text.literal(c), b -> { cat = c; scroll = 0; search.setText(""); rebuild(); })
                    .dimensions(x0 + i * (bw + 1), 32, bw, 18).build());
        }
        rebuild();
    }

    private void rebuild() {
        for (ButtonWidget b : dyn) remove(b);
        dyn.clear();
        String q = search.getText().toLowerCase();
        int i = 0;
        for (Module m : ModuleManager.all()) {
            boolean match = q.isEmpty() ? (cat.equals("Semua") || m.category.equals(cat))
                    : (m.name + " " + m.desc + " " + m.category).toLowerCase().contains(q);
            if (!match) continue;
            int x = width / 2 - 160 + (i % 2) * 162, y = 56 + (i / 2) * 24 - scroll;
            i++;
            if (y < 54 || y + 20 > height - 4) continue;
            ButtonWidget b = ButtonWidget.builder(label(m), btn -> { m.toggle(); btn.setMessage(label(m)); })
                    .dimensions(x, y, 158, 20).tooltip(Tooltip.of(Text.literal(m.desc))).build();
            addDrawableChild(b);
            dyn.add(b);
        }
        rows = (i + 1) / 2;
    }

    @Override public boolean mouseScrolled(double mx, double my, double hx, double vy) {
        int max = Math.max(0, rows * 24 - (height - 60));
        scroll = Math.max(0, Math.min(max, scroll - (int) (vy * 24)));
        rebuild();
        return true;
    }

    @Override public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private static Text label(Module m) {
        return Text.literal(m.name + ": " + (m.isEnabled() ? "ON" : "OFF")).formatted(m.isEnabled() ? Formatting.AQUA : Formatting.GRAY);
    }
}
