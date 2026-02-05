package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class VoidBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;
        current.updated = true;

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;

                Pixel neighbor = world.getPixel(x + dx, y + dy);
                if (neighbor != null && neighbor.material != Material.AIR &&
                    neighbor.material != Material.VOID && !neighbor.material.isTool()) {
                    neighbor.setMaterial(Material.AIR);
                }
            }
        }
    }
}
