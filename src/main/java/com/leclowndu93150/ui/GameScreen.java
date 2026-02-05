package com.leclowndu93150.ui;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.render.SandPanel;
import com.leclowndu93150.world.PixelWorld;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameScreen extends Screen implements Runnable {
    private PixelWorld world;
    private SandPanel canvas;
    private GameControlBar controlBar;
    private MaterialSelector materialSelector;
    private BrushController brush;

    private volatile boolean running = false;
    private Thread gameThread;
    private int frameCount = 0;
    private long lastFpsTime = System.currentTimeMillis();

    private static final Material[] HOTKEYS = {
        Material.SAND,
        Material.WATER,
        Material.STONE,
        Material.FIRE,
        Material.LAVA,
        Material.WOOD,
        Material.METAL,
        Material.GUNPOWDER,
        Material.PLANT,
        Material.AIR
    };

    public GameScreen() {
        setLayout(new BorderLayout());
        brush = new BrushController();
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e);
            }
        });
    }

    private void handleKeyPress(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (keyCode >= KeyEvent.VK_1 && keyCode <= KeyEvent.VK_9) {
            int index = keyCode - KeyEvent.VK_1;
            if (index < HOTKEYS.length) {
                brush.setMaterial(HOTKEYS[index]);
                materialSelector.selectMaterial(HOTKEYS[index]);
            }
        } else if (keyCode == KeyEvent.VK_0) {
            brush.setMaterial(Material.AIR);
            materialSelector.selectMaterial(Material.AIR);
        } else if (keyCode == KeyEvent.VK_SPACE) {
            controlBar.togglePause();
        } else if (keyCode == KeyEvent.VK_C) {
            if (world != null) world.clear();
        } else if (keyCode == KeyEvent.VK_H) {
            brush.setMaterial(Material.HEAT_TOOL);
            materialSelector.selectMaterial(Material.HEAT_TOOL);
        } else if (keyCode == KeyEvent.VK_J) {
            brush.setMaterial(Material.COLD_TOOL);
            materialSelector.selectMaterial(Material.COLD_TOOL);
        } else if (keyCode == KeyEvent.VK_ESCAPE) {
            stopGame();
            manager.showScreen("menu");
        }
    }

    private void initGame() {
        removeAll();

        GameSettings settings = GameSettings.get();
        int worldW = settings.getWorldWidth();
        int worldH = settings.getWorldHeight();
        int scale = settings.getRenderScale();

        world = new PixelWorld(worldW, worldH);
        canvas = new SandPanel(worldW, worldH, scale);
        canvas.setWorld(world);
        brush.attach(world, canvas);

        canvas.addMouseListener(brush);
        canvas.addMouseMotionListener(brush);
        canvas.addMouseWheelListener(brush);

        add(canvas, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Theme.BG_MEDIUM);

        materialSelector = new MaterialSelector(material -> brush.setMaterial(material));

        JScrollPane scrollPane = new JScrollPane(materialSelector);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER));
        scrollPane.setBackground(Theme.BG_MEDIUM);
        scrollPane.getViewport().setBackground(Theme.BG_MEDIUM);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(16);

        controlBar = new GameControlBar(brush, m -> {}, () -> {
            stopGame();
            manager.showScreen("menu");
        });
        controlBar.setWorld(world);
        controlBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER));

        bottomPanel.add(scrollPane, BorderLayout.CENTER);
        bottomPanel.add(controlBar, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
        requestFocusInWindow();
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();

        while (running) {
            int targetFps = GameSettings.get().getTargetFps();
            boolean unlimited = targetFps == 0;
            double nsPerTick = unlimited ? 0 : 1_000_000_000.0 / targetFps;

            long now = System.nanoTime();
            double delta = unlimited ? 1 : (now - lastTime) / nsPerTick;

            if (unlimited || delta >= 1) {
                if (!controlBar.isPaused()) {
                    int speed = controlBar.getSimulationSpeed();
                    int updates = Math.max(1, speed / 60);
                    for (int i = 0; i < updates; i++) {
                        world.update();
                    }
                }

                canvas.updatePixels();
                canvas.repaint();

                frameCount++;
                lastTime = now;
            }

            long currentTime = System.currentTimeMillis();
            if (currentTime - lastFpsTime >= 1000) {
                controlBar.updateStats(frameCount);
                frameCount = 0;
                lastFpsTime = currentTime;
            }

            if (!unlimited) {
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            } else {
                Thread.yield();
            }
        }
    }

    public void startGame() {
        if (running) return;
        running = true;
        gameThread = new Thread(this, "GameLoop");
        gameThread.start();
    }

    public void stopGame() {
        running = false;
        if (gameThread != null) {
            try {
                gameThread.join(1000);
            } catch (InterruptedException ignored) {
            }
        }
    }

    @Override
    public void onShow() {
        initGame();
        startGame();

        SwingUtilities.invokeLater(() -> {
            manager.resizeFrame(Theme.scaled(1100), Theme.scaled(800));
            requestFocusInWindow();
        });
    }

    @Override
    public void onHide() {
        stopGame();
    }
}
