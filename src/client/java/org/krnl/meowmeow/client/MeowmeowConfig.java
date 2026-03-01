package org.krnl.meowmeow.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.file.Path;

public class MeowmeowConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("meowmeow.json");

    private static MeowmeowConfig instance;

    public String customEnding = "喵";
    public String skipMarker = "#n";

    public static MeowmeowConfig getInstance() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    private static MeowmeowConfig load() {
        File file = CONFIG_PATH.toFile();
        if (file.exists()) {
            try (Reader reader = new FileReader(file)) {
                MeowmeowConfig config = GSON.fromJson(reader, MeowmeowConfig.class);
                if (config != null) return config;
            } catch (IOException ignored) {}
        }
        return new MeowmeowConfig();
    }

    public void save() {
        try (Writer writer = new FileWriter(CONFIG_PATH.toFile())) {
            GSON.toJson(this, writer);
        } catch (IOException ignored) {}
    }
}
