package dev.jetclient.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public final class JetConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("jetclient.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static Map<String, Boolean> enabled = new LinkedHashMap<>();

    private static class Data { Map<String, Boolean> enabled; }

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                Data d = GSON.fromJson(Files.readString(FILE), Data.class);
                if (d != null && d.enabled != null) enabled = d.enabled;
            }
        } catch (Exception e) { System.err.println("[JetClient] gagal membaca config: " + e); }
    }

    public static void save() {
        try {
            Data d = new Data();
            d.enabled = enabled;
            Files.writeString(FILE, GSON.toJson(d));
        } catch (Exception e) { System.err.println("[JetClient] gagal menyimpan config: " + e); }
    }
}
