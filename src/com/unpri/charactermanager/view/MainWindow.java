package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.Character;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class MainWindow extends JFrame {
    public static final int HIGHLIGHT_MIN_LEVEL = 5;
    public static final int LOW_LEVEL_DISABLED_THRESHOLD = 1;

    private final CharacterManager manager;
    private final JPanel listPanel;
    private final JLabel averageLevelLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager v0.4 — Sprint #4 (TP10)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBackground(AppTheme.BACKGROUND_MAIN);
        rootPanel.setBorder(AppTheme.PANEL_PADDING);
        rootPanel.setOpaque(true);

        JLabel headerLabel = new JLabel("Character Roster & Theme Preview (v0.4)");
        headerLabel.setFont(AppTheme.FONT_TITLE);
        headerLabel.setForeground(AppTheme.TEXT_PRIMARY);
        rootPanel.add(headerLabel, BorderLayout.NORTH);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(AppTheme.BACKGROUND_MAIN);
        listPanel.setOpaque(true);

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setPreferredSize(new Dimension(560, 320));
        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND_MAIN);
        scrollPane.setBorder(null);
        rootPanel.add(scrollPane, BorderLayout.CENTER);

        averageLevelLabel = new JLabel();
        averageLevelLabel.setFont(AppTheme.FONT_MONO_META);
        averageLevelLabel.setForeground(AppTheme.ACCENT_STAT);
        rootPanel.add(averageLevelLabel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
        refreshView();
    }

    public final void refreshView() {
        listPanel.removeAll();

        ArrayList<Character> characters = manager.getAllCharacters();
        if (characters.isEmpty()) {
            JLabel emptyLabel = new JLabel("Belum ada karakter terdaftar.");
            emptyLabel.setFont(AppTheme.FONT_CARD_REGULAR);
            emptyLabel.setForeground(AppTheme.TEXT_MUTED);
            listPanel.add(emptyLabel);
        } else {
            for (Character c : characters) {
                JPanel card = createCharacterCard(c);
                listPanel.add(card);
                listPanel.add(Box.createVerticalStrut(8));
            }
        }

        averageLevelLabel.setText(String.format("Rata-rata Level: %.2f", manager.getAverageLevel()));

        listPanel.revalidate();
        listPanel.repaint();
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createCharacterCard(Character c) {
        JPanel card = new JPanel(new BorderLayout(8, 4));
        card.setBackground(AppTheme.SURFACE_CARD);
        card.setBorder(AppTheme.CARD_BORDER);
        card.setOpaque(true);

        boolean isHighLevel = c.getLevel() >= HIGHLIGHT_MIN_LEVEL;
        boolean isStarterLevel = c.getLevel() <= LOW_LEVEL_DISABLED_THRESHOLD;

        JLabel titleLabel = new JLabel(String.format("%s  [Lv.%d]", c.getName(), c.getLevel()));
        titleLabel.setFont(isHighLevel ? AppTheme.FONT_CARD_HIGHLIGHT : AppTheme.FONT_CARD_REGULAR);
        titleLabel.setForeground(isHighLevel ? AppTheme.HIGHLIGHT_GOLD : AppTheme.TEXT_PRIMARY);

        JLabel roleLabel = new JLabel(c.getType().name());
        roleLabel.setFont(AppTheme.FONT_MONO_META);
        roleLabel.setForeground(AppTheme.colorFor(c.getType()));
        roleLabel.setOpaque(true);
        roleLabel.setBackground(AppTheme.BACKGROUND_MAIN);

        JLabel statsLabel = new JLabel(String.format(
                "HP: %d  |  ATK: %d  |  Mana: %d  |  Status: %s",
                c.getHitPoints(),
                c.getAttackPower(),
                c.getMana(),
                c.isAlive() ? "Alive" : "Defeated"
        ));
        statsLabel.setFont(AppTheme.FONT_MONO_META);
        statsLabel.setForeground(isHighLevel ? AppTheme.HIGHLIGHT_GOLD : AppTheme.TEXT_MUTED);

        // Properti tambahan #1: Tooltip detail statistik
        String tooltipText = String.format(
                "<html><b>%s</b> (%s)<br/>Level: %d | HP: %d | ATK: %d | Mana: %d</html>",
                c.getName(),
                c.getType().name(),
                c.getLevel(),
                c.getHitPoints(),
                c.getAttackPower(),
                c.getMana()
        );
        card.setToolTipText(tooltipText);
        titleLabel.setToolTipText(tooltipText);
        statsLabel.setToolTipText(tooltipText);

        // Properti tambahan #2: setEnabled(false) untuk karakter level 1
        boolean enabled = !isStarterLevel;
        card.setEnabled(enabled);
        titleLabel.setEnabled(enabled);
        roleLabel.setEnabled(enabled);
        statsLabel.setEnabled(enabled);

        card.add(titleLabel, BorderLayout.WEST);
        card.add(roleLabel, BorderLayout.EAST);
        card.add(statsLabel, BorderLayout.SOUTH);

        return card;
    }
}