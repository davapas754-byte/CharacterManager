package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {
    private final ArrayList<Character> characters;

    public CharacterManager() {
        this.characters = new ArrayList<>();
    }

    /**
     * Menambahkan karakter baru ke dalam daftar jika belum null dan namanya belum terdaftar.
     *
     * @param character objek Character yang ingin ditambahkan
     * @return true jika berhasil ditambahkan, false jika null atau nama sudah digunakan
     */
    public boolean addCharacter(Character character) {
        if (character == null || findByName(character.getName()) != null) {
            return false;
        }
        return characters.add(character);
    }

    /**
     * Mencari karakter berdasarkan nama yang sama persis.
     *
     * @param name nama karakter yang dicari
     * @return objek Character jika ditemukan, atau null jika tidak ditemukan
     */
    public Character findByName(String name) {
        if (name == null) {
            return null;
        }
        for (Character c : characters) {
            if (name.equals(c.getName())) {
                return c;
            }
        }
        return null;
    }

    /**
     * Menghapus karakter dari daftar berdasarkan nama.
     *
     * @param name nama karakter yang ingin dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {
        Character target = findByName(name);
        if (target == null) {
            return false;
        }
        return characters.remove(target);
    }

    /**
     * Mengembalikan jumlah karakter yang tersimpan di dalam manager.
     *
     * @return jumlah total karakter
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Mengembalikan salinan ArrayList baru agar referensi list internal tidak dapat
     * dimodifikasi secara langsung dari luar class.
     *
     * @return salinan ArrayList berisi karakter yang terdaftar
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Menghitung rata-rata level seluruh karakter yang terdaftar.
     * Mengembalikan 0.0 jika daftar kosong agar terhindar dari pembagian nol.
     *
     * @return rata-rata level karakter, atau 0.0 jika tidak ada karakter
     */
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }
        int totalLevel = 0;
        for (Character c : characters) {
            totalLevel += c.getLevel();
        }
        return (double) totalLevel / characters.size();
    }

    /**
     * Mengembalikan daftar karakter yang memiliki tipe sesuai parameter.
     *
     * @param type tipe karakter (CharacterType) yang ingin difilter
     * @return ArrayList baru berisi karakter dengan tipe yang sesuai
     */
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();
        if (type == null) {
            return result;
        }
        for (Character c : characters) {
            if (c.getType() == type) {
                result.add(c);
            }
        }
        return result;
    }

    /**
     * Mencari dan mengembalikan karakter dengan attackPower tertinggi di dalam daftar.
     * Menjaga encapsulation karena tidak mengekspos ArrayList internal dan hanya
     * membaca status karakter yang dikelola.
     *
     * @return karakter dengan attackPower tertinggi, atau null jika daftar kosong
     */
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