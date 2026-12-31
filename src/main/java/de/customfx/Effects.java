package de.customfx;

import java.util.Random;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;

public final class Effects {
    public static final String[] NAMES = {"Explosion", "Riesen-Explosion", "Blitz-Funken",
            "Herzen", "Totem", "Seelenfeuer", "Kirschblüten", "End-Sterne", "Aus"};
    public static final String[] SHAPES = {"Kugel", "Ring", "Säule"};
    public static final String[] SIZES = {"Klein", "Mittel", "Groß"};
    public static final String[] SOUNDS = {"Explosion", "Donner", "Glocke", "Amethyst", "Aus"};

    private static final String[] SOUND_IDS = {"entity.generic.explode",
            "entity.lightning_bolt.thunder", "block.bell.use", "block.amethyst_block.chime"};
    private static final Random RANDOM = new Random();

    private Effects() {}

    public static void play(Level level, double x, double y, double z) {
        ParticleOptions particle = switch (Config.effect) {
            case 0 -> ParticleTypes.EXPLOSION;
            case 1 -> ParticleTypes.EXPLOSION_EMITTER;
            case 2 -> ParticleTypes.ELECTRIC_SPARK;
            case 3 -> ParticleTypes.HEART;
            case 4 -> ParticleTypes.TOTEM_OF_UNDYING;
            case 5 -> ParticleTypes.SOUL_FIRE_FLAME;
            case 6 -> ParticleTypes.CHERRY_LEAVES;
            case 7 -> ParticleTypes.END_ROD;
            default -> null;
        };

        if (particle != null) {
            // Explosionen sind riesig, deshalb davon nur wenige
            int base = Config.effect == 0 ? 4 : Config.effect == 1 ? 1 : 50;
            int count = base * (Config.size + 1);
            double radius = 0.8 * (Config.size + 1);

            for (int i = 0; i < count; i++) {
                double angle = RANDOM.nextDouble() * Math.PI * 2;
                double up = RANDOM.nextDouble() * 2 - 1;
                double flat = Math.sqrt(1 - up * up);
                double dx = Math.cos(angle) * flat;
                double dy = up;
                double dz = Math.sin(angle) * flat;

                if (Config.shape == 1) {          // Ring
                    dx = Math.cos(angle);
                    dy = 0;
                    dz = Math.sin(angle);
                } else if (Config.shape == 2) {   // Saeule
                    dx *= 0.25;
                    dy = RANDOM.nextDouble() * 2.5;
                    dz *= 0.25;
                }

                level.addParticle(particle,
                        x + dx * radius, y + dy * radius, z + dz * radius,
                        dx * 0.15, dy * 0.15, dz * 0.15);
            }
        }

        if (Config.sound < SOUND_IDS.length) {
            SoundEvent sound = SoundEvent.createVariableRangeEvent(
                    Identifier.withDefaultNamespace(SOUND_IDS[Config.sound]));
            level.playLocalSound(x, y, z, sound, SoundSource.PLAYERS, 1.0f, 1.0f, false);
        }
    }
}
