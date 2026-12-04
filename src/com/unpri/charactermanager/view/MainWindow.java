package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.Character;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class MainWindow extends JFrame {
    public static final int HIGHLIGHT_MIN_LEVEL = 5;
    public static final int DISABLED_MAX_LEVEL = 1;

    private final CharacterManager manager;
    private final JLabel titleLabel;
    private final JPanel listPanel;
    private final JLabel avgLevelLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager v0.4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(AppTheme.BG_WINDOW);
        root.setBorder(AppTheme.WINDOW_PADDING);
        root.setOpaque(true);

        titleLabel = new JLabel("", SwingConstants.CENTER);
        titleLabel.setFont(AppTheme.FONT_HEADER);
        titleLabel.setForeground(AppTheme.TEXT_LIGHT);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        root.add(titleLabel, BorderLayout.NORTH);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(AppTheme.BG_WINDOW);
        listPanel.setOpaque(true);

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setPreferredSize(new Dimension(460, 320));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(AppTheme.BG_WINDOW);
        root.add(scrollPane, BorderLayout.CENTER);

        avgLevelLabel = new JLabel("", SwingConstants.CENTER);
        avgLevelLabel.setFont(AppTheme.FONT_FOOTER);
        avgLevelLabel.setForeground(AppTheme.STAT_ACCENT);
        root.add(avgLevelLabel, BorderLayout.SOUTH);

        setContentPane(root);
        refreshView();
    }

    public final void refreshView() {
        ArrayList<Character> characters = manager.getAllCharacters();
        titleLabel.setText(String.format("Daftar Karakter (%d)", characters.size()));

        listPanel.removeAll();

        if (characters.isEmpty()) {
            JLabel empty = new JLabel("Belum ada karakter", SwingConstants.CENTER);
            empty.setFont(AppTheme.FONT_ROW_REGULAR);
            empty.setForeground(AppTheme.TEXT_SUBTLE);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            listPanel.add(empty);
        } else {
            for (Character c : characters) {
                JLabel row = createCharacterRow(c);
                listPanel.add(row);
                listPanel.add(Box.createVerticalStrut(10));
            }
        }

        avgLevelLabel.setText(String.format("Rata-rata Level: %.2f", manager.getAverageLevel()));

        listPanel.revalidate();
        listPanel.repaint();
        pack();
        setLocationRelativeTo(null);
    }

    private JLabel createCharacterRow(Character c) {
        String text = String.format(
                "%s | %s | Lv.%d | HP:%d | ATK:%d",
                c.getName(),
                c.getType().name(),
                c.getLevel(),
                c.getHitPoints(),
                c.getAttackPower()
        );

        JLabel row = new JLabel(text, SwingConstants.CENTER);
        row.setOpaque(true);
        row.setBackground(AppTheme.colorFor(c.getType()));
        row.setBorder(AppTheme.ROW_BORDER);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, row.getPreferredSize().height));
        row.setAlignmentX(Component.CENTER_ALIGNMENT);

        boolean isHighLevel = c.getLevel() >= HIGHLIGHT_MIN_LEVEL;
        row.setFont(isHighLevel ? AppTheme.FONT_ROW_HIGHLIGHT : AppTheme.FONT_ROW_REGULAR);
        row.setForeground(isHighLevel ? AppTheme.LEVEL_HIGHLIGHT_TEXT : AppTheme.TEXT_LIGHT);

        // Properti tambahan #1: Tooltip detail statistik
        row.setToolTipText(String.format(
                "%s (%s) — Lv.%d | HP: %d | ATK: %d | Mana: %d",
                c.getName(),
                c.getType().name(),
                c.getLevel(),
                c.getHitPoints(),
                c.getAttackPower(),
                c.getMana()
        ));

        // Properti tambahan #2: Nonaktifkan baris karakter level <= 1
        row.setEnabled(c.getLevel() > DISABLED_MAX_LEVEL);

        return row;
    }
}