package com.leclowndu93150.ui;

import java.io.*;
import java.util.Properties;

public class GameSettings {
    private static final String SETTINGS_FILE = "sandbox_settings.properties";

    private int worldWidth = 400;
    private int worldHeight = 300;
    private int renderScale = 2;
    private float uiScale = 1.0f;
    private int targetFps = 60;
    private boolean fullscreen = false;

    private static GameSettings instance;

    public static GameSettings get() {
        if (instance == null) {
            instance = new GameSettings();
            instance.load();
        }
        return instance;
    }

    public void load() {
        File file = new File(SETTINGS_FILE);
        if (!file.exists()) return;

        try (FileInputStream fis = new FileInputStream(file)) {
            Properties props = new Properties();
            props.load(fis);
            worldWidth = Integer.parseInt(props.getProperty("worldWidth", "400"));
            worldHeight = Integer.parseInt(props.getProperty("worldHeight", "300"));
            renderScale = Integer.parseInt(props.getProperty("renderScale", "2"));
            uiScale = Float.parseFloat(props.getProperty("uiScale", "1.0"));
            targetFps = Integer.parseInt(props.getProperty("targetFps", "60"));
            fullscreen = Boolean.parseBoolean(props.getProperty("fullscreen", "false"));
            applyScale();
        } catch (Exception ignored) {
        }
    }

    public void save() {
        try (FileOutputStream fos = new FileOutputStream(SETTINGS_FILE)) {
            Properties props = new Properties();
            props.setProperty("worldWidth", String.valueOf(worldWidth));
            props.setProperty("worldHeight", String.valueOf(worldHeight));
            props.setProperty("renderScale", String.valueOf(renderScale));
            props.setProperty("uiScale", String.valueOf(uiScale));
            props.setProperty("targetFps", String.valueOf(targetFps));
            props.setProperty("fullscreen", String.valueOf(fullscreen));
            props.store(fos, "Pixel Physics Sandbox Settings");
        } catch (Exception ignored) {
        }
    }

    public void applyScale() {
        Theme.setScale(uiScale);
    }

    public int getWorldWidth() { return worldWidth; }
    public void setWorldWidth(int w) { worldWidth = Math.max(100, Math.min(800, w)); }

    public int getWorldHeight() { return worldHeight; }
    public void setWorldHeight(int h) { worldHeight = Math.max(100, Math.min(600, h)); }

    public int getRenderScale() { return renderScale; }
    public void setRenderScale(int s) { renderScale = Math.max(1, Math.min(4, s)); }

    public float getUiScale() { return uiScale; }
    public void setUiScale(float s) {
        uiScale = Math.max(0.5f, Math.min(3.0f, s));
        applyScale();
    }

    public int getTargetFps() { return targetFps; }
    public void setTargetFps(int fps) { targetFps = Math.max(0, Math.min(300, fps)); }

    public boolean isUnlimitedFps() { return targetFps == 0; }

    public boolean isFullscreen() { return fullscreen; }
    public void setFullscreen(boolean f) { fullscreen = f; }

    public int getCanvasWidth() { return worldWidth * renderScale; }
    public int getCanvasHeight() { return worldHeight * renderScale; }
}
