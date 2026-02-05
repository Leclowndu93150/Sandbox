package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class FireBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();
    private static final int[] DX = {-1, 0, 1, -1, 1, -1, 0, 1};
    private static final int[] DY = {-1, -1, -1, 0, 0, 1, 1, 1};

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;

        current.updated = true;

        if (current.material == Material.EMBER) {
            updateEmber(world, x, y, current);
            return;
        }

        current.lifetime--;
        if (current.lifetime <= 0) {
            Material decaysTo = current.material.getDecaysTo();
            current.setMaterial(decaysTo != null ? decaysTo : Material.SMOKE);
            return;
        }

        updateFireColor(current);

        for (int i = 0; i < 8; i++) {
            int nx = x + DX[i];
            int ny = y + DY[i];

            if (!world.inBounds(nx, ny)) continue;

            Pixel neighbor = world.getPixel(nx, ny);
            if (neighbor == null) continue;

            Material neighborMat = neighbor.material;

            if (neighborMat == Material.GUNPOWDER && RANDOM.nextFloat() < 0.15f) {
                explode(world, nx, ny);
            } else if (neighborMat.canHeat() && RANDOM.nextFloat() < 0.15f) {
                Material heated = neighborMat.getHeatsTo();
                if (heated == Material.FIRE) {
                    neighbor.setMaterial(Material.FIRE);
                    neighbor.lifetime = Material.FIRE.getLifetime() + RANDOM.nextInt(20);
                } else if (heated != null) {
                    neighbor.setMaterial(heated);
                }
            }
        }

        if (RANDOM.nextFloat() < 0.2f) {
            int above = y - 1;
            if (world.inBounds(x, above)) {
                Pixel abovePixel = world.getPixel(x, above);
                if (abovePixel != null && abovePixel.material == Material.AIR) {
                    world.swap(x, y, x, above);
                }
            }
        }
    }

    private void updateEmber(PixelWorld world, int x, int y, Pixel current) {
        current.lifetime--;
        if (current.lifetime <= 0) {
            Material decaysTo = current.material.getDecaysTo();
            current.setMaterial(decaysTo != null ? decaysTo : Material.SAND);
            return;
        }

        for (int i = 0; i < 8; i++) {
            int nx = x + DX[i];
            int ny = y + DY[i];

            if (!world.inBounds(nx, ny)) continue;

            Pixel neighbor = world.getPixel(nx, ny);
            if (neighbor != null && neighbor.material.canHeat() && RANDOM.nextFloat() < 0.05f) {
                Material heated = neighbor.material.getHeatsTo();
                if (heated == Material.FIRE) {
                    neighbor.setMaterial(Material.FIRE);
                }
            }
        }

        int below = y + 1;
        if (world.inBounds(x, below)) {
            Pixel belowPixel = world.getPixel(x, below);
            if (belowPixel != null && belowPixel.material == Material.AIR) {
                world.swap(x, y, x, below);
            }
        }
    }

    private void updateFireColor(Pixel fire) {
        int baseR = 255;
        int baseG = 100 + RANDOM.nextInt(100);
        int baseB = RANDOM.nextInt(50);
        fire.color = 0xFF000000 | (baseR << 16) | (baseG << 8) | baseB;
    }

    private void explode(PixelWorld world, int cx, int cy) {
        int radius = 3 + RANDOM.nextInt(3);
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                if (dx * dx + dy * dy <= radius * radius) {
                    int nx = cx + dx;
                    int ny = cy + dy;
                    if (world.inBounds(nx, ny)) {
                        Pixel p = world.getPixel(nx, ny);
                        if (p != null && p.material != Material.STONE && p.material != Material.METAL && p.material != Material.OBSIDIAN) {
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
}
