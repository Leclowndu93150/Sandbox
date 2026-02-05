package com.leclowndu93150.world;

import com.leclowndu93150.material.Material;

import java.util.Random;

public class Pixel {
    private static final Random RANDOM = new Random();

    public Material material;
    public int color;
    public int lifetime;
    public boolean updated;
    public float temperature;

    public Pixel() {
        setMaterial(Material.AIR);
    }

    public Pixel(Material material) {
        setMaterial(material);
    }

    public void setMaterial(Material material) {
        this.material = material;
        this.color = varyColor(material.getColor());
        this.lifetime = material.getLifetime();
        this.updated = false;
        this.temperature = 20f;
    }

    public void copyFrom(Pixel other) {
        this.material = other.material;
        this.color = other.color;
        this.lifetime = other.lifetime;
        this.updated = other.updated;
        this.temperature = other.temperature;
    }

    private int varyColor(int baseColor) {
        int a = (baseColor >> 24) & 0xFF;
        int r = (baseColor >> 16) & 0xFF;
        int g = (baseColor >> 8) & 0xFF;
        int b = baseColor & 0xFF;

        int variation = RANDOM.nextInt(21) - 10;
        r = clamp(r + variation, 0, 255);
        g = clamp(g + variation, 0, 255);
        b = clamp(b + variation, 0, 255);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    public boolean isAir() {
        return material == Material.AIR;
    }

    public void clear() {
        setMaterial(Material.AIR);
    }
}
