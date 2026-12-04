package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.Character;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class MainWindow extends JFrame {
    private final CharacterManager manager;
    private final JPanel listPanel;
    private final JLabel averageLevelLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager — Sprint #3 (TP8)");
        setSize(520, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel headerLabel = new JLabel("Daftar Karakter Terdaftar");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 12, 0, 12));
        add(headerLabel, BorderLayout.NORTH);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));

        JScrollPane scrollPane = new JScrollPane(listPanel);
        add(scrollPane, BorderLayout.CENTER);

        averageLevelLabel = new JLabel();
        averageLevelLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        averageLevelLabel.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        add(averageLevelLabel, BorderLayout.SOUTH);

        refreshView();
    }

    public final void refreshView() {
        listPanel.removeAll();

        ArrayList<Character> characters = manager.getAllCharacters();
        if (characters.isEmpty()) {
            listPanel.add(new JLabel("Belum ada karakter yang terdaftar."));
        } else {
            for (Character c : characters) {
                String info = String.format(
                        "%s (%s) — Lv.%d | HP: %d | ATK: %d | Mana: %d | Alive: %s",
                        c.getName(),
                        c.getType(),
                        c.getLevel(),
                        c.getHitPoints(),
                        c.getAttackPower(),
                        c.getMana(),
                        c.isAlive()
                );
                JLabel itemLabel = new JLabel(info);
                itemLabel.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
                listPanel.add(itemLabel);
            }
        }

        averageLevelLabel.setText(String.format("Rata-rata Level: %.2f", manager.getAverageLevel()));

        listPanel.revalidate();
        listPanel.repaint();
    }
}