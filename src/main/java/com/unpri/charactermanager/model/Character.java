package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {

    private static int totalCharacterCreated = 0;

    private final int id;
    private String name;
    private CharacterType type;
    private int level;
    private int hp;

    // Constructor
    public Character(String name, CharacterType type, int level) {

        setName(name);
        setType(type);
        validateLevel(level);

        this.level = level;
        this.hp = calculateHP(level);

        totalCharacterCreated++;
        this.id = totalCharacterCreated;
    }

    // Validasi nama
    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama karakter tidak boleh kosong."
            );
        }

        if (name.trim().length() > 20) {
            throw new IllegalArgumentException(
                    "Nama maksimal 20 karakter."
            );
        }

        this.name = name.trim();
    }

    // Validasi role
    public void setType(CharacterType type) {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Role karakter tidak boleh kosong."
            );
        }

        this.type = type;
    }

    // Validasi level
    private void validateLevel(int level) {

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus antara 1 sampai 99."
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "MAGE maksimal level 60."
            );
        }
    }

    // Menghitung HP
    private int calculateHP(int level) {
        return 100 + (level * 10);
    }

    // Mengubah level
    public void setLevel(int level) {

        validateLevel(level);

        this.level = level;
        this.hp = calculateHP(level);
    }

    // Getter ID
    public int getId() {
        return id;
    }

    // Getter nama
    public String getName() {
        return name;
    }

    // Getter role
    public CharacterType getType() {
        return type;
    }

    // Getter level
    public int getLevel() {
        return level;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Total karakter yang pernah dibuat
    public static int getTotalCharacterCreated() {
        return totalCharacterCreated;
    }

    // Membandingkan karakter berdasarkan nama
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Character)) {
            return false;
        }

        Character other = (Character) obj;

        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }

    @Override
    public String toString() {

        return "ID: " + id
                + " | Nama: " + name
                + " | Role: " + type
                + " | Level: " + level
                + " | HP: " + hp;
    }
}