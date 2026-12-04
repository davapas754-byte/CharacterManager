package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {
    public static final Color BG_WINDOW = new Color(24, 28, 36);
    public static final Color BG_CARD_FALLBACK = new Color(36, 42, 54);
    public static final Color TEXT_LIGHT = new Color(241, 245, 249);
    public static final Color TEXT_SUBTLE = new Color(148, 163, 184);
    public static final Color STAT_ACCENT = new Color(250, 204, 21);
    public static final Color LEVEL_HIGHLIGHT_TEXT = new Color(254, 240, 138);

    public static final Color ROLE_WARRIOR = new Color(153, 27, 27);
    public static final Color ROLE_MAGE = new Color(30, 64, 175);
    public static final Color ROLE_ARCHER = new Color(22, 101, 52);
    public static final Color ROLE_ROGUE = new Color(107, 33, 168);

    public static final Font FONT_HEADER = new Font("SansSerif", Font.BOLD, 18);
    public static final Font FONT_ROW_REGULAR = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FONT_ROW_HIGHLIGHT = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FONT_FOOTER = new Font("SansSerif", Font.PLAIN, 12);

    public static final Border WINDOW_PADDING = BorderFactory.createEmptyBorder(14, 14, 14, 14);
    public static final Border ROW_BORDER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(71, 85, 105), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
    );

    private AppTheme() {
    }

    public static Color colorFor(CharacterType type) {
        if (type == null) {
            return BG_CARD_FALLBACK;
        }
        return switch (type) {
            case WARRIOR -> ROLE_WARRIOR;
            case MAGE -> ROLE_MAGE;
            case ARCHER -> ROLE_ARCHER;
            case ROGUE -> ROLE_ROGUE;
        };
    }
}