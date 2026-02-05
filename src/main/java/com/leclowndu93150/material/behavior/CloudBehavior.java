package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class CloudBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;
        current.updated = true;

        if (y > 50 && RANDOM.nextFloat() < 0.1f) {
            Pixel above = world.getPixel(x, y - 1);
            if (above != null && above.material == Material.AIR) {
                world.swap(x, y, x, y - 1);
                return;
            }
        }

        if (RANDOM.nextFloat() < 0.3f) {
            int dx = RANDOM.nextInt(3) - 1;
            Pixel side = world.getPixel(x + dx, y);
            if (side != null && side.material == Material.AIR) {
                world.swap(x, y, x + dx, y);
                return;
            }
        }

        if (RANDOM.nextFloat() < 0.005f) {
            Pixel below = world.getPixel(x, y + 1);
            if (below != null && below.material == Material.AIR) {
                if (y < 100) {
                    below.setMaterial(Material.SNOW);
                } else {
                    below.setMaterial(Material.WATER);
                }
            }
        }

        if (RANDOM.nextFloat() < 0.01f) {
            boolean nearCloud = false;
            for (int dx = -2; dx <= 2; dx++) {
                Pixel p = world.getPixel(x + dx, y);
                if (p != null && p.material == Material.CLOUD && dx != 0) {
                    nearCloud = true;
                    break;
                }
            }
            if (nearCloud) {
                int dx = RANDOM.nextBoolean() ? -1 : 1;
                Pixel side = world.getPixel(x + dx, y);
                if (side != null && side.material == Material.AIR) {
                    side.setMaterial(Material.CLOUD);
                }
            }
        }
    }
}
