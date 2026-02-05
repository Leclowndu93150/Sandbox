package com.leclowndu93150.ui;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.material.MaterialState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;

public class MaterialSelector extends JPanel {
    private Material selectedMaterial = Material.SAND;
    private final MaterialButton[] buttons;

    public MaterialSelector(Consumer<Material> onSelect) {
        Material[] materials = Material.values();

        setLayout(new FlowLayout(FlowLayout.CENTER, Theme.scaled(4), Theme.scaled(4)));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(
                Theme.scaled(6), Theme.scaled(10), Theme.scaled(6), Theme.scaled(10)));

        buttons = new MaterialButton[materials.length];

        for (int i = 0; i < materials.length; i++) {
            Material material = materials[i];
            MaterialButton button = new MaterialButton(material);

            int index = i;
            button.addActionListener(e -> {
                selectedMaterial = material;
                updateSelection(index);
                onSelect.accept(material);
            });

            buttons[i] = button;
            add(button);
        }

        updateSelection(1);
    }

    private void updateSelection(int selectedIndex) {
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setSelected(i == selectedIndex);
        }
    }

    public Material getSelectedMaterial() {
        return selectedMaterial;
    }

    public void selectMaterial(Material material) {
        for (int i = 0; i < buttons.length; i++) {
            if (Material.values()[i] == material) {
                selectedMaterial = material;
                updateSelection(i);
                return;
            }
        }
    }

    private static class MaterialButton extends JButton {
        private final Material material;
        private final Color matColor;
        private boolean isChosen = false;
        private boolean hovered = false;
        private final String tooltipTitle;
        private final String tooltipDesc;

        MaterialButton(Material material) {
            this.material = material;
            this.matColor = new Color(material.getColor());
            this.tooltipTitle = material.name();
            this.tooltipDesc = buildDescription(material);

            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(Theme.scaled(50), Theme.scaled(32)));
            setToolTipText(tooltipTitle);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        private String buildDescription(Material mat) {
            return switch (mat) {
                case HEAT_TOOL -> "Tool: Apply heat [H]\nMelts, evaporates, ignites";
                case COLD_TOOL -> "Tool: Apply cold [J]\nFreezes, solidifies, extinguishes";
                case SPARK_TOOL -> "Tool: Ignite flammables\nSingle point ignition";
                case WIND_RIGHT_TOOL -> "Tool: Push particles right\nAffects powders, liquids, gases";
                case WIND_LEFT_TOOL -> "Tool: Push particles left\nAffects powders, liquids, gases";
                case CLONE -> "Chaos: Duplicates adjacent material\nInfinite replication";
                case VOID -> "Chaos: Destroys everything\nAnnihilates all matter";
                case VIRUS -> "Chaos: Infects and spreads\nConverts materials to itself";
                case FAUCET -> "Spawner: Emits water\nPlace to create water source";
                case DRAIN -> "Remover: Deletes adjacent pixels\nPlace to remove materials";
                case ELECTRICITY -> "Energy: Electric current\nTravels through conductors";
                case PLANT -> "Nature: Grows with water\nFlammable vegetation";
                case SEED -> "Nature: Becomes plant\nNeeds water and soil";
                case CLOUD -> "Weather: Forms from steam\nRains water or snow";
                case NITRO -> "Explosive: Very unstable\nMassive explosion!";
                default -> buildDefaultDescription(mat);
            };
        }

        private String buildDefaultDescription(Material mat) {
            StringBuilder sb = new StringBuilder();
            MaterialState state = mat.getState();
            sb.append("Type: ").append(state.name().charAt(0))
              .append(state.name().substring(1).toLowerCase());

            if (mat.isFlammable()) sb.append("\nFlammable");
            if (mat.getHeatLevel() > 0) sb.append("\nHeat Source");
            if (mat.isConductive()) sb.append("\nConductive");
            if (mat.canHeat()) sb.append("\nHeats to: ").append(mat.getHeatsTo().name());
            if (mat.canCool()) sb.append("\nCools to: ").append(mat.getCoolsTo().name());
            return sb.toString();
        }

        @Override
        public JToolTip createToolTip() {
            GameTooltip tip = new GameTooltip();
            tip.setComponent(this);
            tip.setContent(tooltipTitle, tooltipDesc);
            return tip;
        }

        @Override
        public void setSelected(boolean selected) {
            this.isChosen = selected;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int arc = 6;

            if (isChosen) {
                g2.setColor(Theme.ACCENT);
                g2.fill(new RoundRectangle2D.Float(0, 0, w, h, arc + 2, arc + 2));
            }

            int inset = isChosen ? 2 : 0;
            g2.setColor(matColor);
            g2.fill(new RoundRectangle2D.Float(inset, inset, w - inset * 2, h - inset * 2, arc, arc));

            if (hovered && !isChosen) {
                g2.setColor(new Color(255, 255, 255, 50));
                g2.fill(new RoundRectangle2D.Float(inset, inset, w - inset * 2, h - inset * 2, arc, arc));
            }

            String name = material.name();
            if (name.length() > 4) name = name.substring(0, 4);

            g2.setFont(new Font("SansSerif", Font.BOLD, Theme.scaled(9)));
            FontMetrics fm = g2.getFontMetrics();

            float[] hsb = Color.RGBtoHSB(matColor.getRed(), matColor.getGreen(), matColor.getBlue(), null);
            g2.setColor(hsb[2] > 0.5f ? new Color(0, 0, 0, 200) : new Color(255, 255, 255, 230));

            int textX = (w - fm.stringWidth(name)) / 2;
            int textY = (h + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(name, textX, textY);

            g2.dispose();
        }
    }
}
