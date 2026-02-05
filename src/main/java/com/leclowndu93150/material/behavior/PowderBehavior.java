package com.leclowndu93150.material.behavior;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.Pixel;
import com.leclowndu93150.world.PixelWorld;

import java.util.Random;

public class PowderBehavior implements MaterialBehavior {
    private static final Random RANDOM = new Random();

    @Override
    public void update(PixelWorld world, int x, int y) {
        Pixel current = world.getPixel(x, y);
        if (current == null || current.updated) return;

        int below = y + 1;

        if (tryMove(world, x, y, x, below)) return;

        boolean goLeft = RANDOM.nextBoolean();
        int dx1 = goLeft ? -1 : 1;
        int dx2 = goLeft ? 1 : -1;

        if (tryMove(world, x, y, x + dx1, below)) return;
        tryMove(world, x, y, x + dx2, below);
    }

    private boolean tryMove(PixelWorld world, int fromX, int fromY, int toX, int toY) {
        if (!world.inBounds(toX, toY)) return false;

        Pixel from = world.getPixel(fromX, fromY);
        Pixel to = world.getPixel(toX, toY);

        if (to == null) return false;

        if (to.material == Material.AIR || canDisplace(from, to)) {
            world.swap(fromX, fromY, toX, toY);
            return true;
        }
        return false;
    }

    private boolean canDisplace(Pixel moving, Pixel target) {
        if (target.material == Material.AIR) return true;
        if (target.material.getState() == com.leclowndu93150.material.MaterialState.SOLID) return false;
        return moving.material.getDensity() > target.material.getDensity();
    }
}
