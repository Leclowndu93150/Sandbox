package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class FaucetBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;
        current.updated = true;

        Material toSpawn = current.material.getSpawns();
        if (toSpawn == null) toSpawn = Material.WATER;

        if (RANDOM.nextFloat() < 0.3f) {
            Pixel below = world.getPixel(x, y + 1);
            if (below != null && below.material == Material.AIR) {
                below.setMaterial(toSpawn);
            }
        }
    }
}
