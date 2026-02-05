package com.leclowndu93150.ui;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.world.PixelWorld;
import com.leclowndu93150.world.WorldSerializer;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.function.Consumer;

public class GameControlBar extends JPanel {
    private final JLabel statsLabel;
    private final JLabel brushLabel;
    private final GameSlider brushSlider;
    private final GameSlider speedSlider;
    private boolean paused = false;
    private int simulationSpeed = 60;
    private PixelWorld world;
    private final GameButton pauseBtn;

    public GameControlBar(BrushController brush, Consumer<Material> onMaterialSelect, Runnable onBackToMenu) {
        setLayout(new BorderLayout(Theme.scaled(10), 0));
        setBackground(Theme.BG_MEDIUM);
        setBorder(BorderFactory.createEmptyBorder(
                Theme.scaled(10), Theme.scaled(15), Theme.scaled(10), Theme.scaled(15)));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.scaled(10), 0));
        leftPanel.setOpaque(false);

        GameButton backBtn = createSmallButton("☰ MENU");
        backBtn.setColors(Theme.BG_LIGHT, new Color(70, 70, 90), Theme.BG_MEDIUM);
        backBtn.setTooltipDescription("Return to main menu");
        backBtn.addActionListener(e -> onBackToMenu.run());
        leftPanel.add(backBtn);

        add(leftPanel, BorderLayout.WEST);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, Theme.scaled(15), 0));
        centerPanel.setOpaque(false);

        brushLabel = createLabel("Brush: " + brush.getBrushSize());
        centerPanel.add(brushLabel);
        brushSlider = new GameSlider(1, 30, brush.getBrushSize());
        brushSlider.setPreferredSize(new Dimension(Theme.scaled(100), Theme.scaled(20)));
        brushSlider.addChangeListener(e -> {
            brush.setBrushSize(brushSlider.getValue());
            brushLabel.setText("Brush: " + brushSlider.getValue());
        });
        brush.setOnBrushSizeChanged(() -> {
            brushSlider.setValue(brush.getBrushSize());
            brushLabel.setText("Brush: " + brush.getBrushSize());
        });
        centerPanel.add(brushSlider);

        centerPanel.add(Box.createHorizontalStrut(Theme.scaled(20)));

        centerPanel.add(createLabel("Speed:"));
        speedSlider = new GameSlider(1, 120, simulationSpeed);
        speedSlider.setPreferredSize(new Dimension(Theme.scaled(100), Theme.scaled(20)));
        speedSlider.addChangeListener(e -> simulationSpeed = speedSlider.getValue());
        centerPanel.add(speedSlider);

        centerPanel.add(Box.createHorizontalStrut(Theme.scaled(20)));

        GameButton clearBtn = createSmallButton("CLEAR");
        clearBtn.setColors(new Color(180, 60, 60), new Color(200, 80, 80), new Color(140, 40, 40));
        clearBtn.setTooltipDescription("Erase all pixels from the world");
        clearBtn.addActionListener(e -> { if (world != null) world.clear(); });
        centerPanel.add(clearBtn);

        GameButton saveBtn = createSmallButton("SAVE");
        saveBtn.setColors(Theme.BG_LIGHT, new Color(70, 70, 90), Theme.BG_MEDIUM);
        saveBtn.setTooltipDescription("Save world to a file");
        saveBtn.addActionListener(e -> saveWorld());
        centerPanel.add(saveBtn);

        GameButton loadBtn = createSmallButton("LOAD");
        loadBtn.setColors(Theme.BG_LIGHT, new Color(70, 70, 90), Theme.BG_MEDIUM);
        loadBtn.setTooltipDescription("Load world from a file");
        loadBtn.addActionListener(e -> loadWorld());
        centerPanel.add(loadBtn);

        pauseBtn = createSmallButton("❚❚");
        pauseBtn.setTooltipDescription("Pause/Resume simulation");
        pauseBtn.addActionListener(e -> {
            paused = !paused;
            pauseBtn.setText(paused ? "▶" : "❚❚");
        });
        centerPanel.add(pauseBtn);

        add(centerPanel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightPanel.setOpaque(false);

        statsLabel = new JLabel("FPS: 0");
        statsLabel.setForeground(Theme.TEXT_DIM);
        statsLabel.setFont(Theme.SMALL);
        rightPanel.add(statsLabel);

        add(rightPanel, BorderLayout.EAST);
    }

    public void setWorld(PixelWorld world) {
        this.world = world;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Theme.TEXT);
        label.setFont(Theme.LABEL);
        return label;
    }

    private GameButton createSmallButton(String text) {
        GameButton btn = new GameButton(text);
        btn.setFont(Theme.SMALL.deriveFont(Font.BOLD));
        btn.setPreferredSize(new Dimension(Theme.scaled(70), Theme.scaled(30)));
        return btn;
    }

    private void saveWorld() {
        if (world == null) return;
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Sand files (*.sand)", "sand"));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            if (!file.getName().endsWith(".sand")) {
                file = new File(file.getAbsolutePath() + ".sand");
            }
            try {
                WorldSerializer.save(world, file);
            } catch (Exception ignored) {
            }
        }
    }

    private void loadWorld() {
        if (world == null) return;
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Sand files (*.sand)", "sand"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                WorldSerializer.load(world, chooser.getSelectedFile());
            } catch (Exception ignored) {
            }
        }
    }

    public void updateStats(int fps) {
        statsLabel.setText("FPS: " + fps);
    }

    public boolean isPaused() {
        return paused;
    }

    public void togglePause() {
        paused = !paused;
        pauseBtn.setText(paused ? "▶" : "❚❚");
    }

    public int getSimulationSpeed() {
        return simulationSpeed;
    }
}
