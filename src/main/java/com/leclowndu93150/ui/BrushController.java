package com.leclowndu93150.ui;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.render.SandPanel;
import com.leclowndu93150.world.PixelWorld;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class BrushController extends MouseAdapter {
    private PixelWorld world;
    private SandPanel panel;
    private Material currentMaterial = Material.SAND;
    private int brushSize = 5;
    private int lastX = -1;
    private int lastY = -1;
    private boolean drawing = false;
    private Runnable onBrushSizeChanged;

    public BrushController() {
    }

    public void attach(PixelWorld world, SandPanel panel) {
        this.world = world;
        this.panel = panel;
    }

    public void setMaterial(Material material) {
        this.currentMaterial = material;
    }

    public void setBrushSize(int size) {
        this.brushSize = Math.max(1, Math.min(50, size));
        if (onBrushSizeChanged != null) {
            onBrushSizeChanged.run();
        }
    }

    public int getBrushSize() {
        return brushSize;
    }

    public void setOnBrushSizeChanged(Runnable callback) {
        this.onBrushSizeChanged = callback;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (panel == null || world == null) return;
        drawing = true;
        lastX = panel.toWorldX(e.getX());
        lastY = panel.toWorldY(e.getY());
        draw(lastX, lastY);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        drawing = false;
        lastX = -1;
        lastY = -1;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (!drawing || panel == null || world == null) return;

        int x = panel.toWorldX(e.getX());
        int y = panel.toWorldY(e.getY());

        if (lastX >= 0 && lastY >= 0) {
            interpolateLine(lastX, lastY, x, y);
        } else {
            draw(x, y);
        }

        lastX = x;
        lastY = y;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        int delta = -e.getWheelRotation();
        setBrushSize(brushSize + delta);
    }

    private void interpolateLine(int x0, int y0, int x1, int y1) {
        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);
        int steps = Math.max(dx, dy);

        if (steps == 0) {
            draw(x0, y0);
            return;
        }

        float xInc = (float) (x1 - x0) / steps;
        float yInc = (float) (y1 - y0) / steps;

        float x = x0;
        float y = y0;

        for (int i = 0; i <= steps; i++) {
            draw(Math.round(x), Math.round(y));
            x += xInc;
            y += yInc;
        }
    }

    private void draw(int x, int y) {
        if (world == null) return;
        if (x < 0 || y < 0 || x >= world.getWidth() || y >= world.getHeight()) {
            return;
        }
        world.drawBrush(x, y, brushSize, currentMaterial);
    }
}
