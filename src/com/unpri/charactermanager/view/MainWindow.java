package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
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
    private final JLabel headerTitleLabel;
    private final JLabel statTotalLabel;
    private final JLabel statAvgLevelLabel;
    private final JLabel statHighLevelLabel;
    private final JLabel statStrongestLabel;
    private final JPanel listContainerPanel;
    private final JPanel legendPanel;
    private final JLabel statusLeftLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager v0.6 — Sprint #6 (TP14)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel rootPanel = new JPanel(new BorderLayout(12, 12));
        rootPanel.setBackground(AppTheme.BG_WINDOW);
        rootPanel.setBorder(AppTheme.WINDOW_PADDING);
        rootPanel.setOpaque(true);

        // --- NORTH: Header + Statistik 2x2 + CharacterFormPanel ---
        JPanel northWrapper = new JPanel(new BorderLayout(8, 8));
        northWrapper.setBackground(AppTheme.BG_WINDOW);
        northWrapper.setOpaque(true);

        headerTitleLabel = new JLabel("Character Manager — Form Input & Validasi (v0.6)", SwingConstants.LEFT);
        headerTitleLabel.setFont(AppTheme.FONT_HEADER);
        headerTitleLabel.setForeground(AppTheme.TEXT_LIGHT);

        JPanel statsGridPanel = new JPanel(new GridLayout(2, 2, 10, 8));
        statsGridPanel.setBackground(AppTheme.BG_WINDOW);
        statsGridPanel.setOpaque(true);

        statTotalLabel = createStatBoxLabel();
        statAvgLevelLabel = createStatBoxLabel();
        statHighLevelLabel = createStatBoxLabel();
        statStrongestLabel = createStatBoxLabel();

        statsGridPanel.add(statTotalLabel);
        statsGridPanel.add(statAvgLevelLabel);
        statsGridPanel.add(statHighLevelLabel);
        statsGridPanel.add(statStrongestLabel);

        JPanel topHeaderAndStats = new JPanel(new BorderLayout(6, 6));
        topHeaderAndStats.setBackground(AppTheme.BG_WINDOW);
        topHeaderAndStats.setOpaque(true);
        topHeaderAndStats.add(headerTitleLabel, BorderLayout.NORTH);
        topHeaderAndStats.add(statsGridPanel, BorderLayout.CENTER);

        CharacterFormPanel formPanel = new CharacterFormPanel(manager, this::refreshList);

        northWrapper.add(topHeaderAndStats, BorderLayout.NORTH);
        northWrapper.add(formPanel, BorderLayout.CENTER);
        rootPanel.add(northWrapper, BorderLayout.NORTH);

        // --- CENTER: Daftar Karakter Berscroll dalam JScrollPane ---
        listContainerPanel = new JPanel();
        listContainerPanel.setLayout(new BoxLayout(listContainerPanel, BoxLayout.Y_AXIS));
        listContainerPanel.setBackground(AppTheme.BG_WINDOW);
        listContainerPanel.setOpaque(true);

        JPanel scrollContentWrapper = new JPanel(new BorderLayout());
        scrollContentWrapper.setBackground(AppTheme.BG_WINDOW);
        scrollContentWrapper.setOpaque(true);
        scrollContentWrapper.add(listContainerPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(scrollContentWrapper);
        scrollPane.setPreferredSize(new Dimension(540, 280));
        scrollPane.setBorder(AppTheme.ROW_BORDER);
        scrollPane.getViewport().setBackground(AppTheme.BG_WINDOW);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        rootPanel.add(scrollPane, BorderLayout.CENTER);

        // --- EAST: Legenda Role ---
        legendPanel = new JPanel();
        legendPanel.setLayout(new BoxLayout(legendPanel, BoxLayout.Y_AXIS));
        legendPanel.setBackground(AppTheme.BG_WINDOW);
        legendPanel.setBorder(AppTheme.ROW_BORDER);
        legendPanel.setOpaque(true);
        buildLegendItems();
        rootPanel.add(legendPanel, BorderLayout.EAST);

        // --- SOUTH: Bar Status ---
        JPanel statusBarPanel = new JPanel(new BorderLayout(8, 0));
        statusBarPanel.setBackground(AppTheme.BG_WINDOW);
        statusBarPanel.setOpaque(true);

        statusLeftLabel = new JLabel("Siap");
        statusLeftLabel.setFont(AppTheme.FONT_FOOTER);
        statusLeftLabel.setForeground(AppTheme.TEXT_SUBTLE);

        JLabel statusRightLabel = new JLabel("v0.6");
        statusRightLabel.setFont(AppTheme.FONT_FOOTER);
        statusRightLabel.setForeground(AppTheme.STAT_ACCENT);

        statusBarPanel.add(statusLeftLabel, BorderLayout.WEST);
        statusBarPanel.add(statusRightLabel, BorderLayout.EAST);
        rootPanel.add(statusBarPanel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
        refreshList();
        pack();
        setMinimumSize(new Dimension(760, 540));
        setLocationRelativeTo(null);
    }

    private JLabel createStatBoxLabel() {
        JLabel label = new JLabel("", SwingConstants.LEFT);
        label.setFont(AppTheme.FONT_FOOTER);
        label.setForeground(AppTheme.STAT_ACCENT);
        label.setBackground(AppTheme.BG_CARD_FALLBACK);
        label.setBorder(AppTheme.ROW_BORDER);
        label.setOpaque(true);
        return label;
    }

    private void buildLegendItems() {
        legendPanel.removeAll();

        JLabel legendHeader = new JLabel("Role Legend");
        legendHeader.setFont(AppTheme.FONT_ROW_HIGHLIGHT);
        legendHeader.setForeground(AppTheme.TEXT_LIGHT);
        legendHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        legendPanel.add(legendHeader);
        legendPanel.add(Box.createVerticalStrut(10));

        for (CharacterType type : CharacterType.values()) {
            JLabel item = new JLabel(type.name());
            item.setFont(AppTheme.FONT_ROW_REGULAR);
            item.setForeground(AppTheme.TEXT_LIGHT);
            item.setBackground(AppTheme.colorFor(type));
            item.setBorder(AppTheme.ROW_BORDER);
            item.setOpaque(true);
            item.setAlignmentX(Component.LEFT_ALIGNMENT);
            item.setMaximumSize(new Dimension(Integer.MAX_VALUE, item.getPreferredSize().height));

            legendPanel.add(item);
            legendPanel.add(Box.createVerticalStrut(8));
        }

        legendPanel.add(Box.createVerticalGlue());
    }

    public final void refreshList() {
        ArrayList<Character> characters = manager.getAllCharacters();
        listContainerPanel.removeAll();

        int highLevelCount = 0;
        for (Character c : characters) {
            if (c.getLevel() >= HIGHLIGHT_MIN_LEVEL) {
                highLevelCount++;
            }
        }

        Character strongest = manager.findStrongest();
        String strongestText = (strongest != null)
                ? strongest.getName() + " (ATK " + strongest.getAttackPower() + ")"
                : "-";

        statTotalLabel.setText("Total Karakter: " + characters.size() + " / " + CharacterManager.MAX_CHARACTERS);
        statAvgLevelLabel.setText(String.format("Rata-rata Level: %.2f", manager.getAverageLevel()));
        statHighLevelLabel.setText("Level >= " + HIGHLIGHT_MIN_LEVEL + ": " + highLevelCount);
        statStrongestLabel.setText("Terkuat: " + strongestText);

        if (characters.isEmpty()) {
            JLabel emptyLabel = new JLabel("Belum ada karakter terdaftar.");
            emptyLabel.setFont(AppTheme.FONT_ROW_REGULAR);
            emptyLabel.setForeground(AppTheme.TEXT_SUBTLE);
            emptyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            listContainerPanel.add(emptyLabel);
        } else {
            for (Character c : characters) {
                JLabel row = createCharacterRow(c);
                listContainerPanel.add(row);
                listContainerPanel.add(Box.createVerticalStrut(8));
            }
        }

        statusLeftLabel.setText("Total karakter aktif: " + characters.size() + " | Form siap menerima input");

        listContainerPanel.revalidate();
        listContainerPanel.repaint();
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

        JLabel row = new JLabel(text, SwingConstants.LEFT);
        row.setOpaque(true);
        row.setBackground(AppTheme.colorFor(c.getType()));
        row.setBorder(AppTheme.ROW_BORDER);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        boolean isHighLevel = c.getLevel() >= HIGHLIGHT_MIN_LEVEL;
        row.setFont(isHighLevel ? AppTheme.FONT_ROW_HIGHLIGHT : AppTheme.FONT_ROW_REGULAR);
        row.setForeground(isHighLevel ? AppTheme.LEVEL_HIGHLIGHT_TEXT : AppTheme.TEXT_LIGHT);

        row.setToolTipText(String.format(
                "%s (%s) — Lv.%d | HP: %d | ATK: %d | Mana: %d",
                c.getName(),
                c.getType().name(),
                c.getLevel(),
                c.getHitPoints(),
                c.getAttackPower(),
                c.getMana()
        ));

        row.setEnabled(c.getLevel() > DISABLED_MAX_LEVEL);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, row.getPreferredSize().height));

        return row;
    }
}