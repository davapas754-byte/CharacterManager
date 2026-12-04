package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {
    public static final int MIN_LEVEL = 1;
    public static final int MAX_LEVEL = 99;
    public static final int MAX_MAGE_LEVEL = 60;
    public static final int MIN_MANA = 0;
    public static final int MAX_MANA = 1000;

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    public Character(String name, CharacterType type) {
        this(name, type, 1, 50);
    }

    public Character(String name, CharacterType type, int level, int mana) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Role karakter tidak boleh null.");
        }
        if (level < MIN_LEVEL || level > MAX_LEVEL) {
            throw new IllegalArgumentException(
                    "Level karakter harus berada di rentang " + MIN_LEVEL + "–" + MAX_LEVEL + "."
            );
        }
        if (type == CharacterType.MAGE && level > MAX_MAGE_LEVEL) {
            throw new IllegalArgumentException(
                    "Karakter bertipe MAGE maksimal level " + MAX_MAGE_LEVEL + "."
            );
        }
        if (mana < MIN_MANA || mana > MAX_MANA) {
            throw new IllegalArgumentException(
                    "Mana karakter harus berada di rentang " + MIN_MANA + "–" + MAX_MANA + "."
            );
        }
        this.name = name.trim();
        this.type = type;
        this.level = level;
        this.mana = mana;
        recalculateStats();
    }

    private void setLevelInternal(int level, CharacterType targetType) {
        if (targetType == null) {
            throw new IllegalArgumentException("Role karakter tidak boleh null.");
        }
        if (level < MIN_LEVEL || level > MAX_LEVEL) {
            throw new IllegalArgumentException(
                    "Level karakter harus berada di rentang " + MIN_LEVEL + "–" + MAX_LEVEL + "."
            );
        }
        if (targetType == CharacterType.MAGE && level > MAX_MAGE_LEVEL) {
            throw new IllegalArgumentException(
                    "Karakter bertipe MAGE maksimal level " + MAX_MAGE_LEVEL + "."
            );
        }
        this.level = level;
    }

    private void recalculateStats() {
        switch (this.type) {
            case WARRIOR -> {
                this.hitPoints = 120 + (this.level - 1) * 25;
                this.attackPower = 18 + (this.level - 1) * 5;
            }
            case MAGE -> {
                this.hitPoints = 80 + (this.level - 1) * 14;
                this.attackPower = 24 + (this.level - 1) * 7;
            }
            case ARCHER -> {
                this.hitPoints = 95 + (this.level - 1) * 18;
                this.attackPower = 21 + (this.level - 1) * 6;
            }
            case ROGUE -> {
                this.hitPoints = 90 + (this.level - 1) * 16;
                this.attackPower = 22 + (this.level - 1) * 6;
            }
            default -> {
                this.hitPoints = 100 + (this.level - 1) * 15;
                this.attackPower = 15 + (this.level - 1) * 4;
            }
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        this.name = name.trim();
    }

    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException("Role karakter tidak boleh null.");
        }
        if (this.level > 0 && type == CharacterType.MAGE && this.level > MAX_MAGE_LEVEL) {
            throw new IllegalArgumentException(
                    "Karakter bertipe MAGE maksimal level " + MAX_MAGE_LEVEL + "."
            );
        }
        this.type = type;
        if (this.level > 0) {
            recalculateStats();
        }
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        CharacterType targetType = (this.type != null) ? this.type : CharacterType.WARRIOR;
        setLevelInternal(level, targetType);
        recalculateStats();
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if (mana < MIN_MANA || mana > MAX_MANA) {
            throw new IllegalArgumentException(
                    "Mana karakter harus berada di rentang " + MIN_MANA + "–" + MAX_MANA + "."
            );
        }
        this.mana = mana;
    }

    public boolean isAlive() {
        return hitPoints > 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Character other)) return false;
        return name != null && other.name != null
                && name.trim().equalsIgnoreCase(other.name.trim());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name == null ? "" : name.trim().toLowerCase());
    }

    @Override
    public String toString() {
        return String.format(
                "%s [%s] Lv.%d (HP: %d, ATK: %d, Mana: %d)",
                name, type, level, hitPoints, attackPower, mana
        );
    }
}