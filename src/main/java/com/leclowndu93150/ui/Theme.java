package com.leclowndu93150.ui;

import java.awt.*;

public class Theme {
    public static final Color BG_DARK = new Color(18, 18, 24);
    public static final Color BG_MEDIUM = new Color(28, 28, 38);
    public static final Color BG_LIGHT = new Color(45, 45, 60);
    public static final Color ACCENT = new Color(255, 107, 53);
    public static final Color ACCENT_HOVER = new Color(255, 140, 90);
    public static final Color ACCENT_DARK = new Color(200, 80, 40);
    public static final Color TEXT = new Color(240, 240, 245);
    public static final Color TEXT_DIM = new Color(160, 160, 175);
    public static final Color SUCCESS = new Color(80, 200, 120);
    public static final Color BORDER = new Color(60, 60, 80);

    public static Font TITLE = new Font("SansSerif", Font.BOLD, 48);
    public static Font HEADING = new Font("SansSerif", Font.BOLD, 24);
    public static Font BUTTON = new Font("SansSerif", Font.BOLD, 16);
    public static Font LABEL = new Font("SansSerif", Font.PLAIN, 14);
    public static Font SMALL = new Font("SansSerif", Font.PLAIN, 12);

    private static float scale = 1.0f;

    public static void setScale(float s) {
        scale = Math.max(0.5f, Math.min(4.0f, s));
        rebuildFonts();
    }

    public static float getScale() {
        return scale;
    }

    private static void rebuildFonts() {
        TITLE = new Font("SansSerif", Font.BOLD, scaled(48));
        HEADING = new Font("SansSerif", Font.BOLD, scaled(24));
        BUTTON = new Font("SansSerif", Font.BOLD, scaled(16));
        LABEL = new Font("SansSerif", Font.PLAIN, scaled(14));
        SMALL = new Font("SansSerif", Font.PLAIN, scaled(12));
    }

    public static int scaled(int value) {
        return Math.round(value * scale);
    }

    public static float scaled(float value) {
        return value * scale;
    }

    public static Dimension scaled(int width, int height) {
        return new Dimension(scaled(width), scaled(height));
    }
}
