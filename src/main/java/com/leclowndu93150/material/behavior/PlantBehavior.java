package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class PlantBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;
        current.updated = true;

        if (current.material == Material.SEED) {
            updateSeed(world, x, y, current);
        } else if (current.material == Material.PLANT) {
            updatePlant(world, x, y, current);
        }
    }

    private void updateSeed(PixelWorld world, int x, int y, Pixel current) {
        Pixel below = world.getPixel(x, y + 1);
        if (below != null && below.material == Material.AIR) {
            world.swap(x, y, x, y + 1);
            return;
        }

        boolean nearWater = hasNeighbor(world, x, y, Material.WATER) || hasNeighbor(world, x, y, Material.MUD);
        boolean onSoil = below != null && (below.material == Material.DIRT || below.material == Material.MUD || below.material == Material.GRASS);

        if (nearWater && onSoil && RANDOM.nextFloat() < 0.05f) {
            current.setMaterial(Material.PLANT);
        }
    }

    private void updatePlant(PixelWorld world, int x, int y, Pixel current) {
        boolean nearWater = hasNeighbor(world, x, y, Material.WATER) || hasNeighbor(world, x, y, Material.MUD);

        if (nearWater && RANDOM.nextFloat() < 0.02f) {
            Pixel above = world.getPixel(x, y - 1);
            if (above != null && above.material == Material.AIR) {
                if (RANDOM.nextFloat() < 0.1f) {
                    above.setMaterial(Material.FLOWER);
                } else {
                    above.setMaterial(Material.PLANT);
                }
                varyColor(above);
            }
        }

        if (nearWater && RANDOM.nextFloat() < 0.01f) {
            int dx = RANDOM.nextBoolean() ? -1 : 1;
            Pixel side = world.getPixel(x + dx, y);
            if (side != null && side.material == Material.AIR) {
                side.setMaterial(Material.PLANT);
                varyColor(side);
            }
        }
    }

    private boolean hasNeighbor(PixelWorld world, int x, int y, Material mat) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                Pixel p = world.getPixel(x + dx, y + dy);
                if (p != null && p.material == mat) return true;
            }
        }
        return false;
    }

    private void varyColor(Pixel p) {
        int base = p.material.getColor();
        int r = ((base >> 16) & 0xFF) + RANDOM.nextInt(30) - 15;
        int g = ((base >> 8) & 0xFF) + RANDOM.nextInt(30) - 15;
        int b = (base & 0xFF) + RANDOM.nextInt(30) - 15;
        r = Math.max(0, Math.min(255, r));
        g = Math.max(0, Math.min(255, g));
        b = Math.max(0, Math.min(255, b));
        p.color = 0xFF000000 | (r << 16) | (g << 8) | b;
    }
}
