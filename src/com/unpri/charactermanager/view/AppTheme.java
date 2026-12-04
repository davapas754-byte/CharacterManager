package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {
    // Minimal 3 warna utama & warna per role
    public static final Color BACKGROUND_MAIN = new Color(24, 27, 36);
    public static final Color SURFACE_CARD = new Color(36, 41, 54);
    public static final Color TEXT_PRIMARY = new Color(238, 242, 247);
    public static final Color TEXT_MUTED = new Color(165, 175, 192);
    public static final Color HIGHLIGHT_GOLD = new Color(255, 204, 51);
    public static final Color ACCENT_STAT = new Color(125, 211, 252);

    public static final Color ROLE_WARRIOR = new Color(239, 83, 80);
    public static final Color ROLE_MAGE = new Color(126, 87, 194);
    public static final Color ROLE_ARCHER = new Color(67, 160, 71);
    public static final Color ROLE_ROGUE = new Color(255, 167, 38);

    // Minimal 3 font (memakai logical family agar aman lintas OS)
    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 18);
    public static final Font FONT_CARD_REGULAR = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FONT_CARD_HIGHLIGHT = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FONT_MONO_META = new Font("Monospaced", Font.PLAIN, 12);

    // Minimal 1 border
    public static final Border CARD_BORDER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 79, 102), 1, true),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
    );
    public static final Border PANEL_PADDING = BorderFactory.createEmptyBorder(14, 16, 14, 16);

    private AppTheme() {
        // Mencegah instansiasi utility class tema
    }

    public static Color colorFor(CharacterType type) {
        if (type == null) {
            return TEXT_PRIMARY;
        }
        return switch (type) {
            case WARRIOR -> ROLE_WARRIOR;
            case MAGE -> ROLE_MAGE;
            case ARCHER -> ROLE_ARCHER;
            case ROGUE -> ROLE_ROGUE;
        };
    }
}