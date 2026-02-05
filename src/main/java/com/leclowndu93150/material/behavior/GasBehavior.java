package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.material.MaterialState;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class GasBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;

        if (current.lifetime > 0) {
            current.lifetime--;
            if (current.lifetime <= 0) {
                Material decaysTo = current.material.getDecaysTo();
                current.setMaterial(decaysTo != null ? decaysTo : Material.AIR);
                return;
            }
        }

        int above = y - 1;

        if (tryMove(world, x, y, x, above)) return;

        boolean goLeft = RANDOM.nextBoolean();
        int dx1 = goLeft ? -1 : 1;
        int dx2 = goLeft ? 1 : -1;

        if (tryMove(world, x, y, x + dx1, above)) return;
        if (tryMove(world, x, y, x + dx2, above)) return;

        if (RANDOM.nextFloat() < 0.3f) {
            int drift = RANDOM.nextBoolean() ? -1 : 1;
            tryMove(world, x, y, x + drift, y);
        }
    }

    private boolean tryMove(PixelWorld world, int fromX, int fromY, int toX, int toY) {
        if (!world.inBounds(toX, toY)) return false;

        Pixel from = world.getPixel(fromX, fromY);
        Pixel to = world.getPixel(toX, toY);

        if (to == null) return false;

        if (to.material == Material.AIR) {
            world.swap(fromX, fromY, toX, toY);
            return true;
        }

        if (to.material.getState() != MaterialState.SOLID &&
            from.material.getDensity() < to.material.getDensity()) {
            world.swap(fromX, fromY, toX, toY);
            return true;
        }

        return false;
    }
}
