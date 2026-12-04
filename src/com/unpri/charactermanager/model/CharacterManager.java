package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {
    public static final int MAX_CHARACTERS = 20;

    private final ArrayList<Character> characters = new ArrayList<>();

    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }
        String normalized = name.trim();
        if (normalized.isEmpty()) {
            return false;
        }
        for (Character c : characters) {
            if (c.getName() != null && c.getName().trim().equalsIgnoreCase(normalized)) {
                return true;
            }
        }
        return false;
    }

    public boolean addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Objek karakter tidak boleh null.");
        }
        if (characters.size() >= MAX_CHARACTERS) {
            throw new IllegalArgumentException(
                    "Kapasitas maksimal daftar karakter tercapai (" + MAX_CHARACTERS + " karakter)."
            );
        }
        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                    "Nama karakter '" + character.getName().trim() + "' sudah digunakan."
            );
        }
        return characters.add(character);
    }

    public boolean removeCharacterByName(String name) {
        if (name == null) {
            return false;
        }
        String target = name.trim();
        return characters.removeIf(c -> c.getName() != null && c.getName().trim().equalsIgnoreCase(target));
    }

    public Character findByName(String name) {
        if (name == null) {
            return null;
        }
        String target = name.trim();
        for (Character c : characters) {
            if (c.getName() != null && c.getName().trim().equalsIgnoreCase(target)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getCount() {
        return characters.size();
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (Character c : characters) {
            total += c.getLevel();
        }
        return (double) total / characters.size();
    }

    public Character findStrongest() {
        if (characters.isEmpty()) {
            return null;
        }
        Character strongest = characters.get(0);
        for (Character c : characters) {
            if (c.getAttackPower() > strongest.getAttackPower()) {
                strongest = c;
            }
        }
        return strongest;
    }
}