package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

public class DrainBehavior implements MaterialBehavior {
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
                    neighbor.material != Material.DRAIN && neighbor.material != Material.FAUCET &&
                    !neighbor.material.isTool()) {
                    neighbor.setMaterial(Material.AIR);
                }
            }
        }
    }
}
