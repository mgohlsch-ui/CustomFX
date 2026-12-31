package de.customfx;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import net.fabricmc.loader.api.FabricLoader;

/** Schreibt die Auswahl als Resource Pack nach .minecraft/resourcepacks/CustomFX. */
public final class Textures {
    // Index 0 = Original, letzter Index = eigenes Bild
    public static final String[] CRYSTAL_NAMES = {"Original", "Rot", "Blau", "Lila", "Grün", "Gold", "Regenbogen", "Eigenes Bild"};
    public static final String[] TOTEM_NAMES = {"Original", "Herz", "Smaragd", "Stern", "Eigenes Bild"};

    private static final String[] CRYSTAL_FILES = {"", "red", "blue", "purple", "green", "gold", "rainbow"};
    private static final String[] TOTEM_FILES = {"", "heart", "emerald", "star"};

    private Textures() {}

    public static void write() throws IOException {
        Path pack = FabricLoader.getInstance().getGameDir().resolve("resourcepacks/CustomFX");
        Files.createDirectories(pack);
        Files.writeString(pack.resolve("pack.mcmeta"),
                "{\"pack\":{\"description\":\"CustomFX\",\"min_format\":104,\"max_format\":104}}");

        apply(pack.resolve("assets/minecraft/textures/entity/end_crystal/end_crystal.png"),
                Config.crystal, CRYSTAL_FILES, "crystal", "crystal.png");
        apply(pack.resolve("assets/minecraft/textures/item/totem_of_undying.png"),
                Config.totem, TOTEM_FILES, "totem", "totem.png");
    }

    private static void apply(Path target, int choice, String[] files, String type, String ownName)
            throws IOException {
        Files.deleteIfExists(target);
        if (choice == 0) return;
        Files.createDirectories(target.getParent());

        if (choice == files.length) {
            Path own = Config.folder().resolve(ownName);
            if (Files.exists(own)) Files.copy(own, target);
            return;
        }

        String resource = "/assets/customfx/packtex/" + type + "_" + files[choice] + ".png";
        try (InputStream in = Textures.class.getResourceAsStream(resource)) {
            if (in == null) throw new IOException("Fehlt im Mod: " + resource);
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
