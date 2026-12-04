package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.ParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.Border;

public class CharacterFormPanel extends JPanel {
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 20;
    public static final int MIN_LEVEL = 1;
    public static final int MAX_LEVEL = 99;
    public static final int DEFAULT_LEVEL = 1;
    public static final int DEFAULT_MANA = 100;

    private static final Color ERROR_BORDER_COLOR = new Color(239, 68, 68);
    private static final Color ERROR_TEXT_COLOR = new Color(252, 165, 165);
    private static final Color SUCCESS_TEXT_COLOR = new Color(110, 231, 183);

    private final CharacterManager manager;
    private final Runnable onCharacterAdded;

    private final JTextField nameField;
    private final JComboBox<CharacterType> roleComboBox;
    private final JSpinner levelSpinner;
    private final JLabel feedbackLabel;

    private final Border originalNameBorder;
    private final Border originalRoleBorder;
    private final Border originalLevelBorder;
    private final Border errorBorder;

    public CharacterFormPanel(CharacterManager manager, Runnable onCharacterAdded) {
        this.manager = manager;
        this.onCharacterAdded = onCharacterAdded;

        setLayout(new BorderLayout(8, 6));
        setBackground(AppTheme.BG_WINDOW);
        setBorder(AppTheme.ROW_BORDER);
        setOpaque(true);

        nameField = new JTextField(16);
        nameField.setFont(AppTheme.FONT_ROW_REGULAR);
        nameField.setBackground(AppTheme.BG_CARD_FALLBACK);
        nameField.setForeground(AppTheme.TEXT_LIGHT);
        nameField.setCaretColor(AppTheme.TEXT_LIGHT);

        roleComboBox = new JComboBox<>(CharacterType.values());
        roleComboBox.setFont(AppTheme.FONT_ROW_REGULAR);
        roleComboBox.setBackground(AppTheme.BG_CARD_FALLBACK);
        roleComboBox.setForeground(AppTheme.TEXT_LIGHT);

        SpinnerNumberModel levelModel = new SpinnerNumberModel(DEFAULT_LEVEL, MIN_LEVEL, MAX_LEVEL, 1);
        levelSpinner = new JSpinner(levelModel);
        levelSpinner.setFont(AppTheme.FONT_ROW_REGULAR);

        originalNameBorder = nameField.getBorder();
        originalRoleBorder = roleComboBox.getBorder();
        originalLevelBorder = levelSpinner.getBorder();
        errorBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ERROR_BORDER_COLOR, 2),
                BorderFactory.createEmptyBorder(2, 4, 2, 4)
        );

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setBackground(AppTheme.BG_WINDOW);
        fieldsPanel.setOpaque(true);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Nama:");
        nameLabel.setFont(AppTheme.FONT_FOOTER);
        nameLabel.setForeground(AppTheme.TEXT_LIGHT);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(AppTheme.FONT_FOOTER);
        roleLabel.setForeground(AppTheme.TEXT_LIGHT);

        JLabel levelLabel = new JLabel("Level (1-99):");
        levelLabel.setFont(AppTheme.FONT_FOOTER);
        levelLabel.setForeground(AppTheme.TEXT_LIGHT);

        JButton addButton = new JButton("Tambah Karakter");
        addButton.setFont(AppTheme.FONT_ROW_REGULAR);

        JButton resetButton = new JButton("Reset");
        resetButton.setFont(AppTheme.FONT_ROW_REGULAR);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        buttonPanel.setBackground(AppTheme.BG_WINDOW);
        buttonPanel.setOpaque(true);
        buttonPanel.add(addButton);
        buttonPanel.add(resetButton);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        fieldsPanel.add(nameLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        fieldsPanel.add(nameField, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        fieldsPanel.add(roleLabel, gbc);

        gbc.gridx = 3;
        gbc.weightx = 0.5;
        fieldsPanel.add(roleComboBox, gbc);

        gbc.gridx = 4;
        gbc.weightx = 0;
        fieldsPanel.add(levelLabel, gbc);

        gbc.gridx = 5;
        gbc.weightx = 0.3;
        fieldsPanel.add(levelSpinner, gbc);

        gbc.gridx = 6;
        gbc.weightx = 0;
        fieldsPanel.add(buttonPanel, gbc);

        feedbackLabel = new JLabel("Masukkan data karakter baru lalu klik Tambah Karakter.");
        feedbackLabel.setFont(AppTheme.FONT_FOOTER);
        feedbackLabel.setForeground(AppTheme.TEXT_SUBTLE);

        add(fieldsPanel, BorderLayout.CENTER);
        add(feedbackLabel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> handleSubmit());
        resetButton.addActionListener(e -> resetForm("Form telah direset.", AppTheme.TEXT_SUBTLE));
    }

    /**
     * Memeriksa nama secara berurutan: kelengkapan -> panjang -> format -> keunikan.
     * Hanya mengembalikan pesan error (atau null bila valid) tanpa menyentuh komponen UI.
     */
    public String validateName(String rawName) {
        if (rawName == null) {
            return "Nama karakter tidak boleh kosong.";
        }
        if (rawName.startsWith("  ")) {
            return "Nama karakter tidak boleh diawali spasi ganda.";
        }

        String trimmed = rawName.trim();
        if (trimmed.isEmpty()) {
            return "Nama karakter tidak boleh kosong.";
        }
        if (trimmed.length() < MIN_NAME_LENGTH || trimmed.length() > MAX_NAME_LENGTH) {
            return "Panjang nama harus " + MIN_NAME_LENGTH + "–" + MAX_NAME_LENGTH + " karakter.";
        }
        if (!trimmed.matches("[A-Za-z0-9 -]+")) {
            return "Format nama hanya boleh berisi huruf, angka, spasi, atau tanda hubung (-).";
        }
        if (manager != null && manager.isNameTaken(trimmed)) {
            return "Nama karakter '" + trimmed + "' sudah digunakan.";
        }
        return null;
    }

    private void clearBorders() {
        nameField.setBorder(originalNameBorder);
        roleComboBox.setBorder(originalRoleBorder);
        levelSpinner.setBorder(originalLevelBorder);
    }

    private void showError(String message, JComponent targetField, Border activeErrorBorder) {
        feedbackLabel.setText("Error: " + message);
        feedbackLabel.setForeground(ERROR_TEXT_COLOR);
        if (activeErrorBorder != null && targetField != null) {
            targetField.setBorder(activeErrorBorder);
        }
        if (targetField != null) {
            targetField.requestFocusInWindow();
        }
    }

    private void handleSubmit() {
        clearBorders();

        try {
            levelSpinner.commitEdit();
        } catch (ParseException ex) {
            showError("Nilai level tidak valid; masukkan angka 1–99.", levelSpinner, errorBorder);
            return;
        }

        String rawName = nameField.getText();
        String nameError = validateName(rawName);
        if (nameError != null) {
            showError(nameError, nameField, errorBorder);
            return;
        }

        Object selectedRoleObj = roleComboBox.getSelectedItem();
        if (!(selectedRoleObj instanceof CharacterType selectedRole)) {
            showError("Role karakter harus dipilih.", roleComboBox, errorBorder);
            return;
        }

        Object spinnerValueObj = levelSpinner.getValue();
        if (!(spinnerValueObj instanceof Integer levelValue)) {
            showError("Nilai level harus berupa bilangan bulat.", levelSpinner, errorBorder);
            return;
        }

        if (levelValue < MIN_LEVEL || levelValue > MAX_LEVEL) {
            showError("Level harus berada di rentang " + MIN_LEVEL + "–" + MAX_LEVEL + ".", levelSpinner, errorBorder);
            return;
        }

        String cleanedName = rawName.trim();

        try {
            Character created = new Character(cleanedName, selectedRole, levelValue, DEFAULT_MANA);
            boolean added = manager.addCharacter(created);
            if (!added) {
                showError("Gagal menambahkan karakter ke daftar.", nameField, errorBorder);
                return;
            }

            nameField.setText("");
            levelSpinner.setValue(DEFAULT_LEVEL);
            feedbackLabel.setText("Berhasil menambahkan karakter '" + cleanedName + "'.");
            feedbackLabel.setForeground(SUCCESS_TEXT_COLOR);

            if (onCharacterAdded != null) {
                onCharacterAdded.run();
            }
        } catch (IllegalArgumentException ex) {
            String msg = ex.getMessage() != null ? ex.getMessage() : "Input tidak valid.";
            boolean isLevelIssue = msg.toLowerCase().contains("level") || msg.toLowerCase().contains("mage");
            if (isLevelIssue) {
                showError(msg, levelSpinner, errorBorder);
            } else {
                showError(msg, nameField, errorBorder);
            }
        }
    }

    private void resetForm(String message, Color messageColor) {
        clearBorders();
        nameField.setText("");
        roleComboBox.setSelectedIndex(0);
        levelSpinner.setValue(DEFAULT_LEVEL);
        feedbackLabel.setText(message);
        feedbackLabel.setForeground(messageColor);
    }
}