package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.material.MaterialState;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class VirusBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;
        current.updated = true;

        Pixel below = world.getPixel(x, y + 1);
        if (below != null && below.material == Material.AIR) {
            world.swap(x, y, x, y + 1);
            return;
        }

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;

                Pixel neighbor = world.getPixel(x + dx, y + dy);
                if (neighbor != null && canInfect(neighbor.material) && RANDOM.nextFloat() < 0.1f) {
                    neighbor.setMaterial(Material.VIRUS);
                    return;
                }
            }
        }

        if (RANDOM.nextFloat() < 0.01f) {
            current.setMaterial(Material.AIR);
        }
    }

    private boolean canInfect(Material mat) {
        if (mat == Material.AIR || mat == Material.VIRUS || mat.isTool()) return false;
        if (mat == Material.FIRE || mat == Material.LAVA || mat == Material.ACID) return false;
        if (mat == Material.VOID || mat == Material.CLONE) return false;
        return mat.getState() != MaterialState.GAS;
    }
}
