package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {
    // Minimal 3 warna utama & warna kartu per role
    public static final Color BG_WINDOW = new Color(18, 20, 29);
    public static final Color BG_CARD_FALLBACK = new Color(45, 52, 72);
    public static final Color TEXT_LIGHT = new Color(248, 250, 252);
    public static final Color TEXT_SUBTLE = new Color(203, 213, 225);
    public static final Color LEVEL_HIGHLIGHT_TEXT = new Color(255, 224, 102);
    public static final Color STAT_ACCENT = new Color(125, 211, 252);

    public static final Color COLOR_WARRIOR = new Color(214, 48, 49);
    public static final Color COLOR_MAGE = new Color(9, 132, 227);
    public static final Color COLOR_ARCHER = new Color(0, 184, 148);
    public static final Color COLOR_ROGUE = new Color(108, 92, 231);

    // Minimal 3 font
    public static final Font FONT_HEADER = new Font("SansSerif", Font.BOLD, 20);
    public static final Font FONT_ROW_REGULAR = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FONT_ROW_HIGHLIGHT = new Font("SansSerif", Font.BOLD, 14);
    public static final Font FONT_FOOTER = new Font("Monospaced", Font.BOLD, 12);

    // Minimal 1 border
    public static final Border ROW_BORDER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 35), 1),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
    );
    public static final Border WINDOW_PADDING = BorderFactory.createEmptyBorder(16, 20, 16, 20);

    private AppTheme() {
    }

    public static Color colorFor(CharacterType type) {
        if (type == null) {
            return BG_CARD_FALLBACK;
        }
        return switch (type) {
            case WARRIOR -> COLOR_WARRIOR;
            case MAGE -> COLOR_MAGE;
            case ARCHER -> COLOR_ARCHER;
            case ROGUE -> COLOR_ROGUE;
        };
    }
}