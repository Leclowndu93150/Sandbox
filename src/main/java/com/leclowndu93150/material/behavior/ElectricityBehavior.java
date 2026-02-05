package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class ElectricityBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();
    private static final int[] DX = {0, 1, 0, -1, 1, 1, -1, -1};
    private static final int[] DY = {-1, 0, 1, 0, -1, 1, 1, -1};

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;
        current.updated = true;

        current.lifetime--;
        if (current.lifetime <= 0) {
            current.setMaterial(Material.AIR);
            return;
        }

        current.color = RANDOM.nextBoolean() ? 0xFFFFFF00 : 0xFFFFFFFF;

        for (int i = 0; i < 8; i++) {
            int nx = x + DX[i];
            int ny = y + DY[i];
            Pixel neighbor = world.getPixel(nx, ny);
            if (neighbor == null) continue;

            if (neighbor.material.isConductive() && RANDOM.nextFloat() < 0.8f) {
                Pixel beyond = world.getPixel(nx + DX[i], ny + DY[i]);
                if (beyond != null && beyond.material == Material.AIR) {
                    beyond.setMaterial(Material.ELECTRICITY);
                    beyond.lifetime = 3;
                } else if (beyond != null && beyond.material.isConductive()) {
                    Pixel further = world.getPixel(nx + DX[i] * 2, ny + DY[i] * 2);
                    if (further != null && further.material == Material.AIR) {
                        further.setMaterial(Material.ELECTRICITY);
                        further.lifetime = 3;
                    }
                }
            }

            if (neighbor.material == Material.WATER) {
                neighbor.setMaterial(Material.STEAM);
            } else if (neighbor.material == Material.GUNPOWDER || neighbor.material == Material.NITRO) {
                neighbor.setMaterial(Material.FIRE);
            } else if (neighbor.material.isFlammable() && RANDOM.nextFloat() < 0.3f) {
                neighbor.setMaterial(Material.FIRE);
            }
        }
    }
}
