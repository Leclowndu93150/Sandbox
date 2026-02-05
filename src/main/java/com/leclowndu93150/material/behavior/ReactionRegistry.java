package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.*;

public class ReactionRegistry {
    private static final Random RANDOM = new Random();
    private static final Map<Long, Reaction> reactions = new HashMap<>();

    static {
        register(Material.WATER, Material.LAVA, (world, x1, y1, x2, y2) -> {
            world.getPixel(x2, y2).setMaterial(Material.STONE);
            world.getPixel(x1, y1).setMaterial(Material.STEAM);
        });

        register(Material.LAVA, Material.WATER, (world, x1, y1, x2, y2) -> {
            world.getPixel(x1, y1).setMaterial(Material.STONE);
            world.getPixel(x2, y2).setMaterial(Material.STEAM);
        });

        register(Material.WATER, Material.SALT, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.1f) {
                world.getPixel(x2, y2).setMaterial(Material.WATER);
            }
        });

        register(Material.ACID, Material.STONE, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.2f) {
                world.getPixel(x2, y2).setMaterial(Material.AIR);
                if (RANDOM.nextFloat() < 0.3f) {
                    world.getPixel(x1, y1).setMaterial(Material.SMOKE);
                }
            }
        });

        register(Material.ACID, Material.METAL, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.05f) {
                world.getPixel(x2, y2).setMaterial(Material.AIR);
                world.getPixel(x1, y1).setMaterial(Material.SMOKE);
            }
        });

        register(Material.ACID, Material.WOOD, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.15f) {
                world.getPixel(x2, y2).setMaterial(Material.AIR);
            }
        });

        register(Material.LAVA, Material.ICE, (world, x1, y1, x2, y2) -> {
            world.getPixel(x2, y2).setMaterial(Material.WATER);
            if (RANDOM.nextFloat() < 0.7f) {
                world.getPixel(x1, y1).setMaterial(Material.STONE);
            }
        });

        register(Material.LAVA, Material.SAND, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.1f) {
                world.getPixel(x2, y2).setMaterial(Material.GLASS);
            }
        });

        register(Material.WATER, Material.FIRE, (world, x1, y1, x2, y2) -> {
            world.getPixel(x2, y2).setMaterial(Material.STEAM);
        });

        register(Material.WATER, Material.DIRT, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.1f) {
                world.getPixel(x2, y2).setMaterial(Material.MUD);
            }
        });

        register(Material.WATER, Material.METAL, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.005f) {
                world.getPixel(x2, y2).setMaterial(Material.RUST);
            }
        });

        register(Material.WATER, Material.CONCRETE_POWDER, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.2f) {
                world.getPixel(x2, y2).setMaterial(Material.CONCRETE);
            }
        });

        register(Material.ACID, Material.PLANT, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.3f) {
                world.getPixel(x2, y2).setMaterial(Material.AIR);
            }
        });

        register(Material.ACID, Material.VIRUS, (world, x1, y1, x2, y2) -> {
            world.getPixel(x2, y2).setMaterial(Material.AIR);
        });

        register(Material.FIRE, Material.VIRUS, (world, x1, y1, x2, y2) -> {
            world.getPixel(x2, y2).setMaterial(Material.AIR);
        });

        register(Material.LAVA, Material.SNOW, (world, x1, y1, x2, y2) -> {
            world.getPixel(x2, y2).setMaterial(Material.WATER);
        });

        register(Material.WATER, Material.SNOW, (world, x1, y1, x2, y2) -> {
            if (RANDOM.nextFloat() < 0.05f) {
                world.getPixel(x2, y2).setMaterial(Material.WATER);
            }
        });
    }

    private static void register(Material a, Material b, Reaction reaction) {
        reactions.put(key(a, b), reaction);
    }

    private static long key(Material a, Material b) {
        return ((long) a.ordinal() << 32) | b.ordinal();
    }

    public static void processReactions(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.material == Material.AIR) return;

        int[] dx = {-1, 0, 1, -1, 1, -1, 0, 1};
        int[] dy = {-1, -1, -1, 0, 0, 1, 1, 1};

        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (!world.inBounds(nx, ny)) continue;

            Pixel neighbor = world.getPixel(nx, ny);
            if (neighbor == null || neighbor.material == Material.AIR) continue;

            Reaction reaction = reactions.get(key(current.material, neighbor.material));
            if (reaction != null) {
                reaction.apply(world, x, y, nx, ny);
                return;
            }

            if (tryHeatReaction(world, current, neighbor, x, y, nx, ny)) {
                return;
            }
        }
    }

    private static boolean tryHeatReaction(PixelWorld world, Pixel source, Pixel target, int sx, int sy, int tx, int ty) {
        float heat = source.material.getHeatLevel();
        if (heat <= 0) return false;

        Material targetMat = target.material;

        if (targetMat == Material.GUNPOWDER && RANDOM.nextFloat() < heat * 0.3f) {
            explode(world, tx, ty, 5);
            return true;
        }

        if (targetMat == Material.NITRO && RANDOM.nextFloat() < heat * 0.5f) {
            explode(world, tx, ty, 10);
            return true;
        }

        if (targetMat.canHeat()) {
            float chance = heat * targetMat.getTransformResistance();
            if (RANDOM.nextFloat() < chance) {
                target.setMaterial(targetMat.getHeatsTo());
                return true;
            }
        }

        return false;
    }

    private static void explode(PixelWorld world, int cx, int cy, int baseRadius) {
        int radius = baseRadius + RANDOM.nextInt(3);
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                if (dx * dx + dy * dy <= radius * radius) {
                    int nx = cx + dx;
                    int ny = cy + dy;
                    if (world.inBounds(nx, ny)) {
                        Pixel p = world.getPixel(nx, ny);
                        if (p != null && p.material != Material.STONE && p.material != Material.METAL) {
                            if (RANDOM.nextFloat() < 0.7f) {
                                p.setMaterial(Material.FIRE);
                                p.lifetime = 20 + RANDOM.nextInt(20);
                            } else {
                                p.setMaterial(Material.SMOKE);
                            }
                        }
                    }
                }
            }
        }
    }

    @FunctionalInterface
    public interface Reaction {
        void apply(PixelWorld world, int x1, int y1, int x2, int y2);
    }
}
