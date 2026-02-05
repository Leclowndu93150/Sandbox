package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class CloneBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();
    private static final int[] DX = {0, 1, 0, -1};
    private static final int[] DY = {-1, 0, 1, 0};

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;
        current.updated = true;

        Material toClone = null;
        for (int i = 0; i < 4; i++) {
            Pixel neighbor = world.getPixel(x + DX[i], y + DY[i]);
            if (neighbor != null && neighbor.material != Material.AIR &&
                neighbor.material != Material.CLONE && !neighbor.material.isTool()) {
                toClone = neighbor.material;
                break;
            }
        }

        if (toClone == null) return;

        for (int i = 0; i < 4; i++) {
            Pixel neighbor = world.getPixel(x + DX[i], y + DY[i]);
            if (neighbor != null && neighbor.material == Material.AIR && RANDOM.nextFloat() < 0.3f) {
                neighbor.setMaterial(toClone);
                return;
            }
        }
    }
}
