package de.customfx;

import java.io.IOException;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    private int row;

    public MenuScreen() {
        super(Component.literal("CustomFX"));
    }

    @Override
    protected void init() {
        row = 0;
        add("§lCustomFX Einstellungen", null).active = false;

        cycle("Mace-Effekt", Effects.NAMES, () -> Config.effect, v -> Config.effect = v);
        cycle("Form", Effects.SHAPES, () -> Config.shape, v -> Config.shape = v);
        cycle("Größe", Effects.SIZES, () -> Config.size, v -> Config.size = v);
        cycle("Sound", Effects.SOUNDS, () -> Config.sound, v -> Config.sound = v);
        cycle("Nur beim Fallen", new String[] {"Nein", "Ja"},
                () -> Config.onlyFalling ? 1 : 0, v -> Config.onlyFalling = v == 1);
        cycle("End Crystal", Textures.CRYSTAL_NAMES, () -> Config.crystal, v -> Config.crystal = v);
        cycle("Totem", Textures.TOTEM_NAMES, () -> Config.totem, v -> Config.totem = v);

        add("Effekt testen", button -> {
            if (minecraft.player != null && minecraft.level != null) {
                var look = minecraft.player.getLookAngle();
                Effects.play(minecraft.level,
                        minecraft.player.getX() + look.x * 4,
                        minecraft.player.getY() + 1.5,
                        minecraft.player.getZ() + look.z * 4);
                onClose();
            }
        });
        add("Texturen anwenden (lädt neu)", button -> {
            try {
                Textures.write();
                Config.save();
                minecraft.reloadResourcePacks();
            } catch (IOException e) {
                button.setMessage(Component.literal("Fehler, siehe Log"));
                System.err.println("[CustomFX] " + e);
            }
        });
        add("Fertig", button -> onClose());
    }

    private void cycle(String label, String[] names, IntSupplier get, IntConsumer set) {
        add(label + ": " + names[get.getAsInt()], button -> {
            set.accept((get.getAsInt() + 1) % names.length);
            button.setMessage(Component.literal(label + ": " + names[get.getAsInt()]));
            Config.save();
        });
    }

    private Button add(String text, Button.OnPress action) {
        // 11 Zeilen, passt auch in kleine Fenster
        int step = Math.min(22, (height - 8) / 11);
        Button button = Button.builder(Component.literal(text), action == null ? b -> {} : action)
                .bounds(width / 2 - 110, 4 + row++ * step, 220, Math.min(20, step - 1))
                .build();
        return addRenderableWidget(button);
    }

    @Override
    public void onClose() {
        Config.save();
        minecraft.gui.setScreen(null);
    }
}
