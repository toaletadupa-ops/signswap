package com.example.signswap;

import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    private static final Gson GSON = new Gson();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("signswap.json");
    private static Config instance = new Config();

    public boolean enabled = true;
    // Własne ustawienie zamiast KeyMapping: drugie przypisanie do F
    // kolidowałoby z vanillową zamianą rąk.
    public int swapKey = GLFW.GLFW_KEY_F;

    public static Config get() {
        return instance;
    }

    public static void load() {
        if (!Files.exists(FILE)) return;
        try {
            Config loaded = GSON.fromJson(Files.readString(FILE), Config.class);
            if (loaded != null) instance = loaded;
        } catch (IOException | RuntimeException e) {
            System.err.println("[SignSwap] Nie można odczytać konfiguracji: " + e);
        }
    }

    public static void save() {
        try {
            Files.writeString(FILE, GSON.toJson(instance));
        } catch (IOException e) {
            System.err.println("[SignSwap] Nie można zapisać konfiguracji: " + e);
        }
    }
}
