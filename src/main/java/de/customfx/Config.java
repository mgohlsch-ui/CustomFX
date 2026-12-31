package de.customfx;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class Config {
    public static int effect = 0;
    public static int shape = 0;
    public static int size = 1;
    public static int sound = 0;
    public static int crystal = 0;
    public static int totem = 0;
    public static boolean onlyFalling = false;

    private Config() {}

    public static Path folder() {
        return FabricLoader.getInstance().getConfigDir().resolve("customfx");
    }

    public static void load() {
        try {
            Files.createDirectories(folder());
            Path file = folder().resolve("settings.properties");
            if (!Files.exists(file)) return;
            Properties p = new Properties();
            try (Reader reader = Files.newBufferedReader(file)) {
                p.load(reader);
            }
            effect = read(p, "effect", effect, Effects.NAMES.length);
            shape = read(p, "shape", shape, Effects.SHAPES.length);
            size = read(p, "size", size, Effects.SIZES.length);
            sound = read(p, "sound", sound, Effects.SOUNDS.length);
            crystal = read(p, "crystal", crystal, Textures.CRYSTAL_NAMES.length);
            totem = read(p, "totem", totem, Textures.TOTEM_NAMES.length);
            onlyFalling = Boolean.parseBoolean(p.getProperty("onlyFalling", "false"));
        } catch (IOException e) {
            System.err.println("[CustomFX] Laden fehlgeschlagen: " + e);
        }
    }

    private static int read(Properties p, String key, int fallback, int length) {
        try {
            int value = Integer.parseInt(p.getProperty(key, ""));
            return value >= 0 && value < length ? value : fallback;
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("effect", String.valueOf(effect));
        p.setProperty("shape", String.valueOf(shape));
        p.setProperty("size", String.valueOf(size));
        p.setProperty("sound", String.valueOf(sound));
        p.setProperty("crystal", String.valueOf(crystal));
        p.setProperty("totem", String.valueOf(totem));
        p.setProperty("onlyFalling", String.valueOf(onlyFalling));
        try (Writer writer = Files.newBufferedWriter(folder().resolve("settings.properties"))) {
            p.store(writer, "CustomFX");
        } catch (IOException e) {
            System.err.println("[CustomFX] Speichern fehlgeschlagen: " + e);
        }
    }
}
