package com.leclowndu93150.material.behavior;

import com.leclowndu93150.world.PixelWorld;

public interface MaterialBehavior {
    void update(PixelWorld world, int x, int y);
    default void react(PixelWorld world, int x, int y) {}
}
