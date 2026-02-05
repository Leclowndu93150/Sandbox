package com.leclowndu93150.ui;

import javax.swing.*;
import java.awt.*;

public class SettingsScreen extends Screen {
    private GameSlider renderScaleSlider;
    private GameSlider worldWidthSlider;
    private GameSlider worldHeightSlider;
    private GameSlider uiScaleSlider;
    private GameSlider fpsSlider;
    private JLabel worldSizeValue;
    private JLabel fpsValue;

    public SettingsScreen() {
        setLayout(new GridBagLayout());
        rebuildUI();
    }

    private void rebuildUI() {
        removeAll();

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setMaximumSize(new Dimension(Theme.scaled(500), Theme.scaled(700)));

        JLabel title = new JLabel("SETTINGS");
        title.setFont(Theme.HEADING);
        title.setForeground(Theme.TEXT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(title);
        content.add(Box.createVerticalStrut(Theme.scaled(30)));

        GameSettings settings = GameSettings.get();

        JPanel renderPanel = createSettingRow("Render Scale");
        renderScaleSlider = new GameSlider(1, 4, settings.getRenderScale());
        JLabel renderValue = new JLabel(settings.getRenderScale() + "x");
        renderValue.setForeground(Theme.ACCENT);
        renderValue.setFont(Theme.LABEL);
        renderScaleSlider.addChangeListener(e -> {
            renderValue.setText(renderScaleSlider.getValue() + "x");
            updateWorldSizeLabel();
        });
        renderPanel.add(renderScaleSlider);
        renderPanel.add(Box.createHorizontalStrut(Theme.scaled(10)));
        renderPanel.add(renderValue);
        content.add(renderPanel);
        content.add(Box.createVerticalStrut(Theme.scaled(20)));

        JPanel widthPanel = createSettingRow("World Width");
        worldWidthSlider = new GameSlider(100, 800, settings.getWorldWidth());
        JLabel widthValue = new JLabel(settings.getWorldWidth() + "px");
        widthValue.setForeground(Theme.ACCENT);
        widthValue.setFont(Theme.LABEL);
        worldWidthSlider.addChangeListener(e -> {
            widthValue.setText(worldWidthSlider.getValue() + "px");
            updateWorldSizeLabel();
        });
        widthPanel.add(worldWidthSlider);
        widthPanel.add(Box.createHorizontalStrut(Theme.scaled(10)));
        widthPanel.add(widthValue);
        content.add(widthPanel);
        content.add(Box.createVerticalStrut(Theme.scaled(20)));

        JPanel heightPanel = createSettingRow("World Height");
        worldHeightSlider = new GameSlider(100, 600, settings.getWorldHeight());
        JLabel heightValue = new JLabel(settings.getWorldHeight() + "px");
        heightValue.setForeground(Theme.ACCENT);
        heightValue.setFont(Theme.LABEL);
        worldHeightSlider.addChangeListener(e -> {
            heightValue.setText(worldHeightSlider.getValue() + "px");
            updateWorldSizeLabel();
        });
        heightPanel.add(worldHeightSlider);
        heightPanel.add(Box.createHorizontalStrut(Theme.scaled(10)));
        heightPanel.add(heightValue);
        content.add(heightPanel);
        content.add(Box.createVerticalStrut(Theme.scaled(10)));

        worldSizeValue = new JLabel();
        worldSizeValue.setForeground(Theme.TEXT_DIM);
        worldSizeValue.setFont(Theme.SMALL);
        worldSizeValue.setAlignmentX(Component.CENTER_ALIGNMENT);
        updateWorldSizeLabel();
        content.add(worldSizeValue);
        content.add(Box.createVerticalStrut(Theme.scaled(25)));

        JPanel uiScalePanel = createSettingRow("UI Scale");
        int uiScalePercent = (int) (settings.getUiScale() * 100);
        uiScaleSlider = new GameSlider(50, 200, uiScalePercent);
        JLabel uiScaleValue = new JLabel(uiScalePercent + "%");
        uiScaleValue.setForeground(Theme.ACCENT);
        uiScaleValue.setFont(Theme.LABEL);
        uiScaleSlider.addChangeListener(e -> uiScaleValue.setText(uiScaleSlider.getValue() + "%"));
        uiScalePanel.add(uiScaleSlider);
        uiScalePanel.add(Box.createHorizontalStrut(Theme.scaled(10)));
        uiScalePanel.add(uiScaleValue);
        content.add(uiScalePanel);
        content.add(Box.createVerticalStrut(Theme.scaled(20)));

        JPanel fpsPanel = createSettingRow("Target FPS");
        fpsSlider = new GameSlider(0, 240, settings.getTargetFps());
        fpsValue = new JLabel(settings.getTargetFps() == 0 ? "Unlimited" : settings.getTargetFps() + " fps");
        fpsValue.setForeground(Theme.ACCENT);
        fpsValue.setFont(Theme.LABEL);
        fpsSlider.addChangeListener(e -> {
            int fps = fpsSlider.getValue();
            fpsValue.setText(fps == 0 ? "Unlimited" : fps + " fps");
        });
        fpsPanel.add(fpsSlider);
        fpsPanel.add(Box.createHorizontalStrut(Theme.scaled(10)));
        fpsPanel.add(fpsValue);
        content.add(fpsPanel);
        content.add(Box.createVerticalStrut(Theme.scaled(35)));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, Theme.scaled(20), 0));
        buttonPanel.setOpaque(false);

        GameButton saveBtn = new GameButton("SAVE");
        saveBtn.addActionListener(e -> saveSettings());

        GameButton backBtn = new GameButton("BACK");
        backBtn.setColors(Theme.BG_LIGHT, new Color(70, 70, 90), Theme.BG_MEDIUM);
        backBtn.addActionListener(e -> manager.showScreen("menu"));

        buttonPanel.add(saveBtn);
        buttonPanel.add(backBtn);
        content.add(buttonPanel);

        add(content);
        revalidate();
        repaint();
    }

    private void saveSettings() {
        GameSettings settings = GameSettings.get();
        settings.setRenderScale(renderScaleSlider.getValue());
        settings.setWorldWidth(worldWidthSlider.getValue());
        settings.setWorldHeight(worldHeightSlider.getValue());
        settings.setUiScale(uiScaleSlider.getValue() / 100f);
        settings.setTargetFps(fpsSlider.getValue());
        settings.save();

        rebuildUI();
        if (manager != null) {
            manager.rebuildAllScreens();
        }
    }

    private JPanel createSettingRow(String label) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Theme.scaled(450), Theme.scaled(40)));

        JLabel lbl = new JLabel(label);
        lbl.setForeground(Theme.TEXT);
        lbl.setFont(Theme.LABEL);
        lbl.setPreferredSize(new Dimension(Theme.scaled(120), Theme.scaled(25)));

        panel.add(lbl);
        panel.add(Box.createHorizontalStrut(Theme.scaled(20)));
        return panel;
    }

    private void updateWorldSizeLabel() {
        if (worldWidthSlider == null || worldHeightSlider == null || renderScaleSlider == null) return;
        int w = worldWidthSlider.getValue();
        int h = worldHeightSlider.getValue();
        int scale = renderScaleSlider.getValue();
        worldSizeValue.setText(String.format("Canvas: %dx%d pixels (%d×%d world)",
                w * scale, h * scale, w, h));
    }

    @Override
    public void onShow() {
        GameSettings s = GameSettings.get();
        renderScaleSlider.setValue(s.getRenderScale());
        worldWidthSlider.setValue(s.getWorldWidth());
        worldHeightSlider.setValue(s.getWorldHeight());
        uiScaleSlider.setValue((int) (s.getUiScale() * 100));
        fpsSlider.setValue(s.getTargetFps());
        updateWorldSizeLabel();
    }

    @Override
    public void onHide() {
    }

    @Override
    public void rebuild() {
        rebuildUI();
    }
}
