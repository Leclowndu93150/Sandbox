package com.leclowndu93150.render;

import com.leclowndu93150.ui.Theme;
import com.leclowndu93150.world.PixelWorld;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

public class SandPanel extends JPanel {
    private int worldWidth;
    private int worldHeight;
    private int scale;
    private BufferedImage image;
    private int[] pixels;
    private PixelWorld world;

    private int renderX, renderY, renderW, renderH;

    public SandPanel(int worldWidth, int worldHeight, int scale) {
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.scale = scale;
        createImage();
        setBackground(Theme.BG_DARK);
    }

    private void createImage() {
        this.image = new BufferedImage(worldWidth, worldHeight, BufferedImage.TYPE_INT_ARGB);
        this.pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
    }

    public void setWorld(PixelWorld world) {
        this.world = world;
    }

    public void updatePixels() {
        if (world == null) return;
        world.writeToPixelArray(pixels);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int panelW = getWidth();
        int panelH = getHeight();

        float worldAspect = (float) worldWidth / worldHeight;
        float panelAspect = (float) panelW / panelH;

        if (panelAspect > worldAspect) {
            renderH = panelH;
            renderW = (int) (panelH * worldAspect);
        } else {
            renderW = panelW;
            renderH = (int) (panelW / worldAspect);
        }

        renderX = (panelW - renderW) / 2;
        renderY = (panelH - renderH) / 2;

        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.drawImage(image, renderX, renderY, renderW, renderH, null);

        g2.setColor(Theme.BORDER);
        g2.drawRect(renderX - 1, renderY - 1, renderW + 1, renderH + 1);
    }

    public int getWorldWidth() {
        return worldWidth;
    }

    public int getWorldHeight() {
        return worldHeight;
    }

    public int toWorldX(int screenX) {
        if (renderW == 0) return 0;
        int localX = screenX - renderX;
        return (int) ((float) localX / renderW * worldWidth);
    }

    public int toWorldY(int screenY) {
        if (renderH == 0) return 0;
        int localY = screenY - renderY;
        return (int) ((float) localY / renderH * worldHeight);
    }

    public boolean isInCanvas(int screenX, int screenY) {
        return screenX >= renderX && screenX < renderX + renderW &&
               screenY >= renderY && screenY < renderY + renderH;
    }
}
